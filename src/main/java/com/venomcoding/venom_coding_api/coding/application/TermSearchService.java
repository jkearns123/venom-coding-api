package com.venomcoding.venom_coding_api.coding.application;

import com.venomcoding.venom_coding_api.coding.application.dto.TermSearchCriteria;
import com.venomcoding.venom_coding_api.coding.application.dto.TermSearchResultDto;
import com.venomcoding.venom_coding_api.coding.domain.model.*;
import com.venomcoding.venom_coding_api.coding.presentation.dto.TaxonomyDto;
import com.venomcoding.venom_coding_api.coding.repository.*;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class TermSearchService {

    private final TermRepository termRepository;
    private final SubsetRepository subsetRepository;
    private final ScopeRepository scopeRepository;
    private final SpeciesBreedMapRepository speciesBreedMapRepository;
    private final TermTaxonMapRepository termTaxonMapRepository;
//    private final TermScopeRepository termScopeRepository;
//    private final TermSubsetRepository termSubsetRepository;
//  private final TermScopeRepository termScopeRepository;
//  private final TermSubsetRepository termSubsetRepository;


    public TermSearchService(TermRepository termRepository, SubsetRepository subsetRepository, ScopeRepository scopeRepository, SpeciesBreedMapRepository speciesBreedMapRepository, TermTaxonMapRepository termTaxonMapRepository) {
        this.termRepository = termRepository;
        this.subsetRepository = subsetRepository;
        this.scopeRepository = scopeRepository;
        this.speciesBreedMapRepository = speciesBreedMapRepository;
        this.termTaxonMapRepository = termTaxonMapRepository;
    }

    public Page<TermSearchResultDto> search(TermSearchCriteria criteria, Pageable pageable) {
        Specification<Term> spec = buildSpecification(criteria);
        Page<Term> page = termRepository.findAll(spec, pageable);
        return page.map(this::toDto);
    }

    public List<TermSearchResultDto> search(TermSearchCriteria criteria) {
        Specification<Term> spec = buildSpecification(criteria);
        List<Term> terms = termRepository.findAll(spec, Sort.by("name").ascending());
        return terms.stream()
                .map(this::toDto)
                .toList();
    }

    public TaxonomyDto getTaxonomy(Long termId){
        Long speciesTermId = speciesBreedMapRepository.findFirstByBreedTermId(termId)
                .map(SpeciesBreedMap::getSpeciesTermId)
                .orElse(termId); // if no mapping, assume termId is already a species term

        // 2) Load the taxon row for that species term
        TermTaxonMap map = termTaxonMapRepository.findById(speciesTermId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No taxonomy mapping (term_taxon_map) found for termId " + speciesTermId));

        TaxonomyDto dto = new TaxonomyDto();
        dto.setSpeciesTermId(speciesTermId);

        // 3) (Optional) get nice display name for UI
        termRepository.findById(speciesTermId).ifPresent(term -> {
            dto.setSpeciesTermName(term.getName());
        });

        mapTaxonomy(map.getClassTaxonomy(),   TaxonomicLevel.CLASS,   dto);
        mapTaxonomy(map.getOrderTaxonomy(),   TaxonomicLevel.ORDER,   dto);
        mapTaxonomy(map.getFamilyTaxonomy(),  TaxonomicLevel.FAMILY,  dto);
        mapTaxonomy(map.getGenusTaxonomy(),   TaxonomicLevel.GENUS,   dto);
        mapTaxonomy(map.getSpeciesTaxonomy(), TaxonomicLevel.SPECIES, dto);

        return dto;
    }

    private void mapTaxonomy(Taxonomy tax, TaxonomicLevel level, TaxonomyDto dto){
        if (tax == null) {
            return; // allow missing ranks
        }
        switch (level) {
            case CLASS -> {
                dto.setClassId(tax.getId());
                dto.setClassScientificName(tax.getScientificName());
            }
            case ORDER -> {
                dto.setOrderId(tax.getId());
                dto.setOrderScientificName(tax.getScientificName());
            }
            case FAMILY -> {
                dto.setFamilyId(tax.getId());
                dto.setFamilyScientificName(tax.getScientificName());
            }
            case GENUS -> {
                dto.setGenusId(tax.getId());
                dto.setGenusScientificName(tax.getScientificName());
            }
            case SPECIES -> {
                dto.setSpeciesNodeId(tax.getId());
                dto.setSpeciesScientificName(tax.getScientificName());
            }
        }
    }

    private Specification<Term> buildSpecification(TermSearchCriteria criteria) {
        return (root, query, cb) -> {
            // We’re joining scopes/subsets, so make results distinct
            query.distinct(true);

            List<Predicate> predicates = new ArrayList<>();

            // name filter (contains, case-insensitive)
            if (criteria.getName() != null && !criteria.getName().isBlank()) {
                String like = "%" + criteria.getName().trim().toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("name")), like));
            }

            // activeOnly filter
            if (Boolean.TRUE.equals(criteria.getActiveOnly())) {
                predicates.add(cb.isTrue(root.get("active")));
            }

            // scopes filter (matching Scope.code)
            if (criteria.getScopes() != null && !criteria.getScopes().isEmpty()) {
                Join<Term, Scope> scopeJoin = root.join("scopes", JoinType.INNER);
                predicates.add(scopeJoin.get("code").in(criteria.getScopes()));
            }

            // subsets filter (matching Subset.name, you can change this to code if you add one)
            if (criteria.getSubsets() != null && !criteria.getSubsets().isEmpty()) {
                Join<Term, Subset> subsetJoin = root.join("subsets", JoinType.LEFT);
                predicates.add(subsetJoin.get("name").in(criteria.getSubsets()));
            }

            // EXCLUDE first_release_code with 'h'
            Join<Term, Release> releaseJoin = root.join("firstRelease", JoinType.LEFT);
            Predicate noHInReleaseCode = cb.or(
                    cb.isNull(releaseJoin.get("code")),
                    cb.notLike(cb.lower(releaseJoin.get("code")), "%h%")
            );
            predicates.add(noHInReleaseCode);

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    private TermSearchResultDto toDto(Term term) {
        List<String> scopeNames = term.getScopes().stream()
                .map(Scope::getName)   // or getCode()
                .sorted()
                .toList();

        List<String> subsetNames = term.getSubsets().stream()
                .map(Subset::getName)
                .sorted()
                .toList();

        TermSearchResultDto dto = new TermSearchResultDto();
        dto.setId(term.getId());
        dto.setTermName(term.getName());
        dto.setActive(term.isActive());
        dto.setScopes(scopeNames);
        dto.setSubsets(subsetNames);

        return dto;
    }

    public List<String> getAllSubsets() {
        List<Subset> subsets = subsetRepository.findAll(Sort.by("name").ascending());
        return subsets.stream()
                .map(Subset::getName)
                .toList();
    }
//
    public List<String> getAllScopes() {
        List<Scope> scopes = scopeRepository.findAll(Sort.by("name").ascending());
        return scopes.stream()
                .map(Scope::getCode)
                .toList();
    }

    public long countTermsBySubsetName(String subsetName) {
        return termRepository.countBySubsetName(subsetName);
    }

    public long countTermsBySubsetNames(List<String> subsetNames) {
        return termRepository.countBySubsetNames(subsetNames);
    }
}

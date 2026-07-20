package com.venomcoding.venom_coding_api.coding.application;

import com.venomcoding.venom_coding_api.coding.application.dto.TermLinkDto;
import com.venomcoding.venom_coding_api.coding.domain.model.RelationType;
import com.venomcoding.venom_coding_api.coding.domain.model.Term;
import com.venomcoding.venom_coding_api.coding.domain.model.TermRelation;
import com.venomcoding.venom_coding_api.coding.repository.RelationTypeRepository;
import com.venomcoding.venom_coding_api.coding.repository.TermRelationRepository;
import com.venomcoding.venom_coding_api.coding.repository.TermRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TermService {
    private final TermRepository termRepository;
    private final TermRelationRepository termRelationRepository;
    private final RelationTypeRepository relationTypeRepository;

    public TermService(TermRepository termRepository, TermRelationRepository termRelationRepository, RelationTypeRepository relationTypeRepository) {
        this.termRepository = termRepository;
        this.termRelationRepository = termRelationRepository;
        this.relationTypeRepository = relationTypeRepository;
    }

    public List<TermRelation> getIsARelationsForTerm(Long termId) {
        Term term = termRepository.findById(termId)
                .orElseThrow(() -> new IllegalArgumentException("Term not found: " + termId));

        RelationType isA = relationTypeRepository.findByName("is a")
                .orElseThrow(() -> new IllegalStateException("Relation type 'is a' not found"));

        return termRelationRepository.findByFromTermAndRelationType(term, isA);
    }

    public List<TermLinkDto> searchTermsForLink(String query) {
        if (query == null || query.isBlank()) {
            return List.of();
        }

        return termRepository.findTop20ByNameContainingIgnoreCaseAndActiveTrue(query)
                .stream()
                .map(this::toLinkDto)
                .collect(Collectors.toList());
    }

    private TermLinkDto toLinkDto(Term term) {
        return new TermLinkDto(term.getId(), term.getName());
    }


}

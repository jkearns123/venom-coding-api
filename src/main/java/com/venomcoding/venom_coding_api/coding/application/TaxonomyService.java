package com.venomcoding.venom_coding_api.coding.application;

import com.venomcoding.venom_coding_api.coding.application.dto.TaxonomyReadDto;
import com.venomcoding.venom_coding_api.coding.domain.model.TaxonRank;
import com.venomcoding.venom_coding_api.coding.domain.model.Taxonomy;
import com.venomcoding.venom_coding_api.coding.repository.TaxonRankRepository;
import com.venomcoding.venom_coding_api.coding.repository.TaxonomyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaxonomyService {

    private final TaxonomyRepository taxonomyRepository;
    private final TaxonRankRepository taxonRankRepository;

    public TaxonomyService(TaxonomyRepository taxonomyRepository, TaxonRankRepository taxonRankRepository) {
        this.taxonomyRepository = taxonomyRepository;
        this.taxonRankRepository = taxonRankRepository;
    }

    @Transactional(readOnly = true)
    public List<TaxonomyReadDto> listByRankName(String rankName) {
        if (rankName == null || rankName.isBlank()) {
            throw new IllegalArgumentException("rankName is required");
        }

        TaxonRank rank = taxonRankRepository.findByNameIgnoreCase(rankName.trim())
                .orElseThrow(() -> new IllegalArgumentException("Unknown taxon rank: " + rankName));

        return taxonomyRepository.findByRank(rank).stream()
                .map(this::toReadDto)
                .toList();
    }

    private TaxonomyReadDto toReadDto(Taxonomy t) {
        return new TaxonomyReadDto(
                t.getId(),
                t.getParent() != null ? t.getParent().getId() : null,
                t.getRank() != null ? t.getRank().getId() : null,
                t.getRank() != null ? t.getRank().getName() : null,
                t.getScientificName()
        );
    }
}

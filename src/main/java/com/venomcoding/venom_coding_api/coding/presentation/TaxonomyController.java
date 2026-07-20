package com.venomcoding.venom_coding_api.coding.presentation;

import com.venomcoding.venom_coding_api.coding.application.TaxonomyService;
import com.venomcoding.venom_coding_api.coding.application.dto.TaxonomyReadDto;
import com.venomcoding.venom_coding_api.coding.domain.model.TaxonRank;
import com.venomcoding.venom_coding_api.coding.domain.model.Taxonomy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/venom/taxonomies")
public class TaxonomyController {

    private final TaxonomyService taxonomyService;

    public TaxonomyController(TaxonomyService taxonomyService) {
        this.taxonomyService = taxonomyService;
    }

    @GetMapping("/by-rank")
    public List<TaxonomyReadDto> listByRank(@RequestParam String rankName) {
        return taxonomyService.listByRankName(rankName);
    }
}

package com.venomcoding.venom_coding_api.coding.presentation;

import com.venomcoding.venom_coding_api.coding.application.RelationTypeService;
import com.venomcoding.venom_coding_api.coding.application.dto.RelationTypeDto;
import com.venomcoding.venom_coding_api.coding.domain.model.RelationType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/venom/relation-types")
public class RelationTypeController {

    private final RelationTypeService relationTypeService;

    public RelationTypeController(RelationTypeService relationTypeService) {
        this.relationTypeService = relationTypeService;
    }

    @GetMapping("/all")
    public List<RelationTypeDto> getAll() {
        return relationTypeService.getAllRelationTypes();
    }

    @GetMapping("/{id}")
    public RelationTypeDto getById(@PathVariable Long id) {
        return relationTypeService.getById(id);
    }
}

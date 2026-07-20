package com.venomcoding.venom_coding_api.coding.application;

import com.venomcoding.venom_coding_api.coding.application.dto.RelationTypeDto;
import com.venomcoding.venom_coding_api.coding.domain.model.RelationType;
import com.venomcoding.venom_coding_api.coding.repository.RelationTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RelationTypeService {
    private final RelationTypeRepository relationTypeRepository;

    public RelationTypeService(RelationTypeRepository relationTypeRepository) {
        this.relationTypeRepository = relationTypeRepository;
    }

    public List<RelationTypeDto> getAllRelationTypes() {
        return relationTypeRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    public RelationTypeDto getById(Long id) {
        RelationType relationType = relationTypeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("RelationType not found: " + id));

        return toDto(relationType);
    }

    private RelationTypeDto toDto(RelationType entity) {
        return new RelationTypeDto(entity.getId(), entity.getName());
    }
}

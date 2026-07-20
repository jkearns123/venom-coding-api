package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.RelationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RelationTypeRepository extends JpaRepository<RelationType, Long> {
    Optional<RelationType> findByName(String name);
}

package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.Scope;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScopeRepository extends JpaRepository<Scope, Long> {
    Optional<Scope> findByCode(String code);
    List<Scope> findAllByOrderByNameAsc();
}

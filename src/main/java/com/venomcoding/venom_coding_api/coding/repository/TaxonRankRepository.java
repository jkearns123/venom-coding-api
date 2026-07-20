package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.TaxonRank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaxonRankRepository extends JpaRepository<TaxonRank,Long> {
    Optional<TaxonRank> findByName(String name);
    Optional<TaxonRank> findByNameIgnoreCase(String name);
}

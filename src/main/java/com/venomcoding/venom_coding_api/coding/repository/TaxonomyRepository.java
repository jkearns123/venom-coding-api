package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.TaxonRank;
import com.venomcoding.venom_coding_api.coding.domain.model.Taxonomy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaxonomyRepository extends JpaRepository<Taxonomy, Long> {

    Optional<Taxonomy> findByRankAndScientificName(TaxonRank rank, String scientificName);

    List<Taxonomy> findByParent(Taxonomy parent);

    List<Taxonomy> findByRank(TaxonRank rank);
}

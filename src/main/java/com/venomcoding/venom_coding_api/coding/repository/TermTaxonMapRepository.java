package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.Term;
import com.venomcoding.venom_coding_api.coding.domain.model.TermTaxonMap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TermTaxonMapRepository extends JpaRepository<TermTaxonMap, Long> {
//    Optional<TermTaxonMap> findByTerm(Term term);
}

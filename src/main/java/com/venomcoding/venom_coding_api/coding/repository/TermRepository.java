package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.Term;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TermRepository extends JpaRepository<Term,Long>, JpaSpecificationExecutor<Term> {
    @EntityGraph(attributePaths = {"scopes", "subsets"})
    Page<Term> findByNameContainingIgnoreCase(String namePart, Pageable pageable);

    @EntityGraph(attributePaths = {"scopes", "subsets"})
    Page<Term> findAllBy(Pageable pageable);

    @EntityGraph(attributePaths = {"scopes", "subsets"})
    Page<Term> findByActiveTrue(Pageable pageable);

    List<Term> findByFirstRelease_Code(String releaseCode);
    List<Term> findByIdIn(List<Long> ids);

    Page<Term> findAll(Specification<Term> spec, Pageable pageable);

    @Query("SELECT COUNT(t) FROM Term t JOIN t.subsets s WHERE s.name = :subsetName")
    long countBySubsetName(String subsetName);

    @Query("SELECT COUNT(DISTINCT t) FROM Term t JOIN t.subsets s WHERE s.name IN :subsetNames")
    long countBySubsetNames(@Param("subsetNames") List<String> subsetNames);

    List<Term> findTop20ByNameContainingIgnoreCaseAndActiveTrue(String namePart);

}

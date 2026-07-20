package com.venomcoding.venom_coding_api.coding.approval.repository;

import com.venomcoding.venom_coding_api.coding.approval.domain.model.TermApprovalQueue;
import com.venomcoding.venom_coding_api.coding.approval.domain.model.TermApprovalStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TermApprovalQueueRepository extends JpaRepository<TermApprovalQueue, Long> {
    @EntityGraph(attributePaths = {"scopes", "translations", "relationships", "relationships.relationType", "relationships.linkedTerm", "createdBy", "reviewedBy", "subset", "taxonomy", "taxonomy.classTaxonomy", "taxonomy.orderTaxonomy", "taxonomy.familyTaxonomy", "taxonomy.genusTaxonomy", "taxonomy.speciesTaxonomy"})
    List<TermApprovalQueue> findByStatusOrderByCreatedAtDesc(TermApprovalStatus status);

    @EntityGraph(attributePaths = {"scopes", "translations", "relationships", "relationships.relationType", "relationships.linkedTerm", "createdBy", "reviewedBy", "subset", "taxonomy", "taxonomy.classTaxonomy", "taxonomy.orderTaxonomy", "taxonomy.familyTaxonomy", "taxonomy.genusTaxonomy", "taxonomy.speciesTaxonomy"})
    java.util.Optional<TermApprovalQueue> findWithDetailsById(Long id);
    List<TermApprovalQueue> findByTermIdOrderByCreatedAtDesc(Long termId);
}

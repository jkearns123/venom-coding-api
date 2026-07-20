package com.venomcoding.venom_coding_api.coding.approval.repository;

import com.venomcoding.venom_coding_api.coding.approval.domain.model.TermApprovalQueueTaxonomy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TermApprovalQueueTaxonomyRepository extends JpaRepository<TermApprovalQueueTaxonomy, Long> {
}

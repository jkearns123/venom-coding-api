package com.venomcoding.venom_coding_api.coding.approval.repository;

import com.venomcoding.venom_coding_api.coding.approval.domain.model.TermApprovalQueueRelation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TermApprovalQueueRelationRepository extends JpaRepository<TermApprovalQueueRelation,Long> {
    List<TermApprovalQueueRelation> findByApproval_Id(Long approvalId);
}

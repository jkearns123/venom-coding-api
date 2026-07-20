package com.venomcoding.venom_coding_api.coding.approval.repository;

import com.venomcoding.venom_coding_api.coding.approval.domain.model.TermApprovalQueueTranslation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TermApprovalQueueTranslationRepository extends JpaRepository<TermApprovalQueueTranslation,Long> {
    List<TermApprovalQueueTranslation> findByApproval_Id(Long approvalId);
}

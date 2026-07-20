package com.venomcoding.venom_coding_api.report.repository;

import com.venomcoding.venom_coding_api.report.domain.ReportJob;
import com.venomcoding.venom_coding_api.report.domain.ReportJobStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReportJobRepository extends JpaRepository<ReportJob, Long> {

    long countByRequestedBy_Id(Long userId);

    Optional<ReportJob> findFirstByRequestedBy_IdOrderByRequestedAtAsc(Long userId);
    Optional<ReportJob> findByPublicId(UUID publicId);
    List<ReportJob> findByRequestedBy_IdOrderByRequestedAtDesc(Long requestedByUserId);

    void deleteByPublicId(UUID publicId);
}

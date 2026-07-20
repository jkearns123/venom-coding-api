package com.venomcoding.venom_coding_api.accessrequest.repository;

import com.venomcoding.venom_coding_api.accessrequest.domain.AccessRequest;
import com.venomcoding.venom_coding_api.accessrequest.domain.AccessRequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AccessRequestRepository extends JpaRepository<AccessRequest, Long>{
    List<AccessRequest> findByUserPublicIdOrderByCreatedAtDesc(UUID userPublicId);

    // All requests with a given status (PENDING, APPROVED, REJECTED)
    List<AccessRequest> findByStatusOrderByCreatedAtDesc(AccessRequestStatus status);

    // Useful if you ever want to search by email too
    List<AccessRequest> findByEmailIgnoreCaseOrderByCreatedAtDesc(String email);
}

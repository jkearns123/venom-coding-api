package com.venomcoding.venom_coding_api.accessrequest.repository;

import com.venomcoding.venom_coding_api.accessrequest.domain.AccessRequestDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccessRequestDocumentRepository extends JpaRepository<AccessRequestDocument,Long> {
}

package com.venomcoding.venom_coding_api.fileasset.repository;

import com.venomcoding.venom_coding_api.fileasset.domain.FileAsset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FileAssetRepository extends JpaRepository<FileAsset,Long> {

    Optional<FileAsset> findFirstByFileNameAndActiveTrueOrderByUploadedAtDesc(String fileName);
}

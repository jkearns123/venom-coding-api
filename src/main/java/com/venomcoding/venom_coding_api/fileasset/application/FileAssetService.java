package com.venomcoding.venom_coding_api.fileasset.application;

import com.venomcoding.venom_coding_api.fileasset.domain.FileAsset;
import com.venomcoding.venom_coding_api.fileasset.repository.FileAssetRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;

@Service
public class FileAssetService {

    private final FileAssetRepository fileAssetRepository;

    public FileAssetService(FileAssetRepository fileAssetRepository) {
        this.fileAssetRepository = fileAssetRepository;
    }

    public FileAsset store(MultipartFile file, String category, String description, Long uploadedBy) {
        FileAsset asset = new FileAsset();
        asset.setFileName(file.getOriginalFilename());
        asset.setMimeType(file.getContentType() != null ? file.getContentType() : "application/octet-stream");
        asset.setFileSizeBytes(file.getSize());
        asset.setCategory(category);
        asset.setDescription(description);
        asset.setUploadedBy(uploadedBy);

        try {
            asset.setData(file.getBytes());
        } catch (IOException e) {
            // Wrap in a runtime exception or a custom one if you prefer
            throw new RuntimeException("Could not read uploaded file bytes", e);
        }

        return fileAssetRepository.save(asset);
    }

    public FileAsset get(Long id) {
        return fileAssetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found with id: " + id));
    }

    public FileAsset getActiveByFileName(String fileName) {
        return fileAssetRepository
                .findFirstByFileNameAndActiveTrueOrderByUploadedAtDesc(fileName)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Active file not found for name: " + fileName
                ));
    }

    public void deactivate(Long id) {
        FileAsset asset = get(id);
        asset.setActive(false);
        fileAssetRepository.save(asset);
    }


}

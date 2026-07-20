package com.venomcoding.venom_coding_api.fileasset.presentation;

import com.venomcoding.venom_coding_api.fileasset.application.FileAssetService;
import com.venomcoding.venom_coding_api.fileasset.domain.FileAsset;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/venom/files")
public class FileAssetController {
    private final FileAssetService fileAssetService;

    public FileAssetController(FileAssetService fileAssetService) {
        this.fileAssetService = fileAssetService;
    }


    @PostMapping("/upload")
    public ResponseEntity<Long> upload(@RequestParam("file") MultipartFile file, @RequestParam(value = "category", required = false) String category, @RequestParam(value = "description", required = false) String description
    ) {
        // TODO: replace null with current logged-in user's id if needed
        Long uploadedBy = null;

        FileAsset saved = fileAssetService.store(file, category, description, uploadedBy);
        return ResponseEntity.ok(saved.getId());
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> download(@PathVariable Long id) {
        FileAsset asset = fileAssetService.get(id);

        String contentType = asset.getMimeType();
        if (contentType == null || contentType.isEmpty()) {
            contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + asset.getFileName() + "\"")
                .contentType(MediaType.parseMediaType(contentType))
                .body(asset.getData());
    }

    @GetMapping("/by-name/{fileName}")
    public ResponseEntity<byte[]> downloadActiveFileByName(@PathVariable String fileName) {
        FileAsset asset = fileAssetService.getActiveByFileName(fileName);

        return ResponseEntity
                .ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + asset.getFileName() + "\"")
                .contentType(MediaType.parseMediaType(asset.getMimeType()))
                .contentLength(asset.getFileSizeBytes())
                .body(asset.getData());
    }

}

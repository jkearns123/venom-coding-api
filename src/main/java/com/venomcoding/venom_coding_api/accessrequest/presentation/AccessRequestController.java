package com.venomcoding.venom_coding_api.accessrequest.presentation;

import com.venomcoding.venom_coding_api.accessrequest.application.AccessRequestCreateDTO;
import com.venomcoding.venom_coding_api.accessrequest.application.AccessRequestService;
import com.venomcoding.venom_coding_api.accessrequest.domain.AccessRequest;
import com.venomcoding.venom_coding_api.accessrequest.domain.AccessRequestDocument;
import com.venomcoding.venom_coding_api.accessrequest.domain.AccessRequestStatus;
import com.venomcoding.venom_coding_api.infrastructure.config.SecurityUtils;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/access-requests")
public class AccessRequestController {

    private final AccessRequestService accessRequestService;

    public AccessRequestController(AccessRequestService accessRequestService) {
        this.accessRequestService = accessRequestService;
    }


    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "', '" + SecurityUtils.ROLE_USER + "', '" + SecurityUtils.ROLE_GUEST + "')")
    @PostMapping(path = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> createAccessRequest(@RequestPart("form") AccessRequestCreateDTO accessRequestCreateDTO, @RequestPart(value = "file", required = false) MultipartFile file, @RequestParam(value = "userPublicId", required = false) UUID userPublicId) throws IOException {
        AccessRequestDocument accessRequestDocument = null;
        if (file != null && !file.isEmpty()) {
            accessRequestDocument = new AccessRequestDocument();
            accessRequestDocument.setData(file.getBytes());
            accessRequestDocument.setFileName(file.getOriginalFilename());
            accessRequestDocument.setContentType(file.getContentType());
            accessRequestDocument.setSizeBytes(file.getSize());
        }

        accessRequestService.createFromDto(accessRequestCreateDTO, accessRequestDocument, userPublicId);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @GetMapping
    public ResponseEntity<List<AccessRequest>> getAll() {
        List<AccessRequest> all = accessRequestService.findAll();
        return ResponseEntity.ok(all);
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @GetMapping("/{id}")
    public ResponseEntity<AccessRequest> getById(@PathVariable Long id) {
        AccessRequest ar = accessRequestService.getById(id);
        return ResponseEntity.ok(ar);
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @GetMapping("/user/{userPublicId}")
    public ResponseEntity<List<AccessRequest>> getByUserPublicId(@PathVariable UUID userPublicId) {
        List<AccessRequest> list = accessRequestService.getByUserPublicId(userPublicId);
        return ResponseEntity.ok(list);
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<AccessRequest>> getByStatus(@PathVariable AccessRequestStatus status) {
        List<AccessRequest> list = accessRequestService.getByStatus(status);
        return ResponseEntity.ok(list);
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @GetMapping("/email")
    public ResponseEntity<List<AccessRequest>> getByEmail(@RequestParam("value") String email) {
        List<AccessRequest> list = accessRequestService.getByEmail(email);
        return ResponseEntity.ok(list);
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @GetMapping("/{id}/document")
    public ResponseEntity<byte[]> downloadDocument(@PathVariable Long id) {
        try {
            var doc = accessRequestService.getDocumentDownloadForRequest(id);

            String safeFileName = doc.getFileName().replace("\"", "");
            String encoded = URLEncoder.encode(safeFileName, StandardCharsets.UTF_8).replace("+", "%20");

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(doc.getContentType()));
            headers.setContentLength(doc.getSize());

            headers.add(HttpHeaders.CONTENT_DISPOSITION,
                    "attachment; filename=\"" + safeFileName + "\"; filename*=UTF-8''" + encoded);

            return new ResponseEntity<>(doc.getData(), headers, HttpStatus.OK);
        } catch (EntityNotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @PutMapping("/{id}/status")
    public ResponseEntity<AccessRequest> updateStatus(
            @PathVariable Long id,
            @RequestParam("value") AccessRequestStatus newStatus
    ) {
        AccessRequest updated = accessRequestService.updateStatus(id, newStatus);
        return ResponseEntity.ok(updated);
    }

}

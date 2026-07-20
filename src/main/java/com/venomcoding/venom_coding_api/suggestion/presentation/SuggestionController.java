package com.venomcoding.venom_coding_api.suggestion.presentation;

import com.venomcoding.venom_coding_api.suggestion.application.SuggestionService;
import com.venomcoding.venom_coding_api.suggestion.application.dto.SuggestionCreateDTO;
import com.venomcoding.venom_coding_api.suggestion.application.dto.SuggestionReviewDTO;
import com.venomcoding.venom_coding_api.suggestion.application.dto.SuggestionSummaryDTO;
import com.venomcoding.venom_coding_api.suggestion.domain.Suggestion;
import com.venomcoding.venom_coding_api.suggestion.domain.SuggestionDocument;
import com.venomcoding.venom_coding_api.suggestion.domain.SuggestionStatus;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriUtils;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/venom/suggestions")
public class SuggestionController {

    private final SuggestionService suggestionService;

    public SuggestionController(SuggestionService suggestionService) {
        this.suggestionService = suggestionService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Suggestion> createSuggestion(@RequestPart("suggestion") SuggestionCreateDTO dto, @RequestPart(value = "files", required = false) MultipartFile[] files) {
        try {
            Suggestion created = suggestionService.createSuggestion(dto, files);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException ex) {
            // e.g. term/user not found, file too large, etc.
            return ResponseEntity.badRequest().build();
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Suggestion> getById(@PathVariable Long id) {
        try {
            Suggestion suggestion = suggestionService.getById(id);
            return ResponseEntity.ok(suggestion);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/list")
    public List<SuggestionSummaryDTO> list(@RequestParam(value = "status", required = false) String status) {
        SuggestionStatus parsed = parseStatusOrNull(status);
        return suggestionService.getByStatus(parsed);
    }

//    @GetMapping("/by-requestor/{publicId}")
//    public Page<Suggestion> getByRequestor(@PathVariable("publicId") UUID publicId, Pageable pageable) {
//        return suggestionService.getSuggestionsByRequestor(publicId, pageable);
//    }

    @GetMapping("/by-requestor/{publicId}")
    public Page<SuggestionSummaryDTO> getByRequestor(
            @PathVariable("publicId") UUID publicId,
            Pageable pageable
    ) {
        return suggestionService.getSuggestionsByRequestor(publicId, pageable);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteSuggestion(@PathVariable Long id) {
        try {
            suggestionService.deleteSuggestion(id);
            return ResponseEntity.noContent().build(); // 204
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build(); // 404 if id not found
        }
    }

    @PostMapping("/{id}/reject")
    // @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    public SuggestionSummaryDTO rejectSuggestion(@PathVariable Long id, @Valid @RequestBody SuggestionReviewDTO dto) {
        return suggestionService.reject(
                id,
                dto.getReviewerUserId(),
                dto.getReviewNotes()
        );
    }

    @PostMapping("/{id}/close")
    // @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    public SuggestionSummaryDTO closeSuggestion(@PathVariable Long id, @Valid @RequestBody SuggestionReviewDTO dto) {
        return suggestionService.close(
                id,
                dto.getReviewerUserId(),
                dto.getReviewNotes()
        );
    }

    @GetMapping("/{suggestionId}/documents/{documentId}/download")
    public ResponseEntity<byte[]> downloadDocument(@PathVariable Long suggestionId,
                                                   @PathVariable Long documentId) {

        SuggestionDocument doc = suggestionService.getDocument(suggestionId, documentId);

        String mimeType = doc.getMimeType() != null ? doc.getMimeType() : "application/octet-stream";
        String fileName = doc.getFileName() != null ? doc.getFileName() : "attachment";
        String encodedFileName = UriUtils.encodePath(fileName, StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(mimeType))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + encodedFileName + "\"")
                .header(HttpHeaders.CONTENT_LENGTH, String.valueOf(doc.getFileSizeBytes()))
                .body(doc.getData());
    }

    private SuggestionStatus parseStatusOrNull(String status) {
        if (status == null || status.isBlank()) return null;
        return SuggestionStatus.valueOf(status.trim().toUpperCase());
    }

}

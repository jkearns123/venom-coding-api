package com.venomcoding.venom_coding_api.coding.presentation;

import com.venomcoding.venom_coding_api.coding.application.EvidenceArticleService;
import com.venomcoding.venom_coding_api.coding.domain.model.EvidenceArticle;
import com.venomcoding.venom_coding_api.infrastructure.config.SecurityUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/venom/evidence-article")
public class EvidenceArticleController {
    private final EvidenceArticleService evidenceArticleService;

    public EvidenceArticleController(EvidenceArticleService evidenceArticleService) {
        this.evidenceArticleService = evidenceArticleService;
    }

    @GetMapping("/search")
    public ResponseEntity<List<EvidenceArticle>> getEvidenceArticle(@RequestParam(value = "category", required = false) String category) {
        List<EvidenceArticle> result = (category == null || category.isBlank())
                ? evidenceArticleService.findAll()
                : evidenceArticleService.findByCategory(category);

        return ResponseEntity.ok(result);
    }

    /**
     * Creates a new evidence article.
     * Accessible only to users with the admin role.
     *
     * @param evidenceArticle the EvidenceArticle object to create
     * @return ResponseEntity containing the created EvidenceArticle
     */
    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @PostMapping
    public ResponseEntity<EvidenceArticle> createEvidence(@RequestBody EvidenceArticle evidenceArticle) {
        EvidenceArticle saved = evidenceArticleService.create(evidenceArticle);
        return ResponseEntity.ok(saved); // or status(HttpStatus.CREATED).body(saved)
    }

    /**
     * Updates an existing evidence article by its ID.
     * Accessible only to users with the admin role.
     *
     * @param id the ID of the evidence article to update
     * @param evidenceArticle the updated EvidenceArticle object
     * @return ResponseEntity containing the updated EvidenceArticle
     */
    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @PutMapping("/{id}")
    public ResponseEntity<EvidenceArticle> updateCitation(@PathVariable Long id, @RequestBody EvidenceArticle evidenceArticle) {

        EvidenceArticle updated = evidenceArticleService.update(id, evidenceArticle);
        return ResponseEntity.ok(updated);
    }

    /**
     * Soft deletes an evidence article by its ID.
     * Accessible only to users with the admin role.
     *
     * @param id the ID of the evidence article to delete
     * @return ResponseEntity with no content if deletion is successful
     */
    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> softDeleteEvidenceArticle(@PathVariable Long id) {
        evidenceArticleService.softDelete(id);
        return ResponseEntity.noContent().build();
    }
}

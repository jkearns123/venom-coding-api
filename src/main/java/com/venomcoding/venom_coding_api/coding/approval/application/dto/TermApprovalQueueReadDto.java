package com.venomcoding.venom_coding_api.coding.approval.application.dto;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class TermApprovalQueueReadDto {

    private Long approvalId;

    private String actionType;
    private String status;

    private Long termId;
    private Long subsetId;
    private String subsetName;

    private String proposedName;
    private String version;
    private String versionReason;

    private Set<Long> scopeIds = new HashSet<>();
    private Set<String> scopeNames;
    private Set<TermApprovalQueueTranslationDto> translations = new HashSet<>();
    private Set<TermApprovalQueueRelationDto> relationships = new HashSet<>();

    private UUID createdByPublicId; // user.publicId (UUID)
    private LocalDateTime createdAt;

    private Long reviewedByUserId;
    private UUID reviewedByPublicId;
    private LocalDateTime reviewedAt;

    private String reviewNotes;

    private TermApprovalQueueTaxonomyDto taxonomy;

    public TermApprovalQueueReadDto() {}

    public String getSubsetName() {
        return subsetName;
    }

    public void setSubsetName(String subsetName) {
        this.subsetName = subsetName;
    }

    public Set<String> getScopeNames() {
        return scopeNames;
    }

    public void setScopeNames(Set<String> scopeNames) {
        this.scopeNames = scopeNames;
    }

    public Long getApprovalId() { return approvalId; }
    public void setApprovalId(Long approvalId) { this.approvalId = approvalId; }

    public String getActionType() { return actionType; }
    public void setActionType(String actionType) { this.actionType = actionType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getTermId() { return termId; }
    public void setTermId(Long termId) { this.termId = termId; }

    public Long getSubsetId() { return subsetId; }
    public void setSubsetId(Long subsetId) { this.subsetId = subsetId; }

    public String getProposedName() { return proposedName; }
    public void setProposedName(String proposedName) { this.proposedName = proposedName; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getVersionReason() { return versionReason; }
    public void setVersionReason(String versionReason) { this.versionReason = versionReason; }

    public Set<Long> getScopeIds() { return scopeIds; }
    public void setScopeIds(Set<Long> scopeIds) { this.scopeIds = scopeIds; }

    public Set<TermApprovalQueueTranslationDto> getTranslations() { return translations; }
    public void setTranslations(Set<TermApprovalQueueTranslationDto> translations) { this.translations = translations; }

    public Set<TermApprovalQueueRelationDto> getRelationships() { return relationships; }
    public void setRelationships(Set<TermApprovalQueueRelationDto> relationships) { this.relationships = relationships; }

    public UUID getCreatedByPublicId() { return createdByPublicId; }
    public void setCreatedByPublicId(UUID createdByPublicId) { this.createdByPublicId = createdByPublicId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public Long getReviewedByUserId() { return reviewedByUserId; }
    public void setReviewedByUserId(Long reviewedByUserId) { this.reviewedByUserId = reviewedByUserId; }

    public UUID getReviewedByPublicId() { return reviewedByPublicId; }
    public void setReviewedByPublicId(UUID reviewedByPublicId) { this.reviewedByPublicId = reviewedByPublicId; }

    public LocalDateTime getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(LocalDateTime reviewedAt) { this.reviewedAt = reviewedAt; }

    public String getReviewNotes() { return reviewNotes; }
    public void setReviewNotes(String reviewNotes) { this.reviewNotes = reviewNotes; }

    public TermApprovalQueueTaxonomyDto getTaxonomy() {
        return taxonomy;
    }

    public void setTaxonomy(TermApprovalQueueTaxonomyDto taxonomy) {
        this.taxonomy = taxonomy;
    }
}

package com.venomcoding.venom_coding_api.coding.approval.application.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class TermApprovalQueueCreateDto {
    /**
     * Required (Suggestion-style): The submitting user publicId (UUID).
     * The service resolves the User via userRepository.findOneByPublicId(...)
     */
    @NotNull
    private UUID createdByUserId;

    @NotBlank
    @Size(max = 10)
    private String actionType; // CREATE/UPDATE/DELETE

    /**
     * Required for UPDATE/DELETE, null for CREATE.
     */
    private Long termId;

    @NotNull
    private Long subsetId;

    @Size(max = 255)
    private String proposedName;

    @Size(max = 10)
    private String version;

    @Size(max = 2000)
    private String versionReason;

    private Set<Long> scopeIds = new HashSet<>();

    @Valid
    private Set<TermApprovalQueueTranslationDto> translations = new HashSet<>();

    @Valid
    private Set<TermApprovalQueueRelationDto> relationships = new HashSet<>();

    private TermApprovalQueueTaxonomyDto taxonomy;


    public TermApprovalQueueCreateDto() {
    }

    public UUID getCreatedByUserId() {
        return createdByUserId;
    }

    public void setCreatedByUserId(UUID createdByUserId) {
        this.createdByUserId = createdByUserId;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public Long getTermId() {
        return termId;
    }

    public void setTermId(Long termId) {
        this.termId = termId;
    }

    public Long getSubsetId() {
        return subsetId;
    }

    public void setSubsetId(Long subsetId) {
        this.subsetId = subsetId;
    }

    public String getProposedName() {
        return proposedName;
    }

    public void setProposedName(String proposedName) {
        this.proposedName = proposedName;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getVersionReason() {
        return versionReason;
    }

    public void setVersionReason(String versionReason) {
        this.versionReason = versionReason;
    }

    public Set<Long> getScopeIds() {
        return scopeIds;
    }

    public void setScopeIds(Set<Long> scopeIds) {
        this.scopeIds = scopeIds;
    }

    public Set<TermApprovalQueueTranslationDto> getTranslations() {
        return translations;
    }

    public void setTranslations(Set<TermApprovalQueueTranslationDto> translations) {
        this.translations = translations;
    }

    public Set<TermApprovalQueueRelationDto> getRelationships() {
        return relationships;
    }

    public void setRelationships(Set<TermApprovalQueueRelationDto> relationships) {
        this.relationships = relationships;
    }

    public TermApprovalQueueTaxonomyDto getTaxonomy() {
        return taxonomy;
    }

    public void setTaxonomy(TermApprovalQueueTaxonomyDto taxonomy) {
        this.taxonomy = taxonomy;
    }
}

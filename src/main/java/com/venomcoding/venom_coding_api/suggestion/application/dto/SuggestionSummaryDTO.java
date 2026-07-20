package com.venomcoding.venom_coding_api.suggestion.application.dto;

import com.venomcoding.venom_coding_api.suggestion.domain.SuggestionStatus;
import com.venomcoding.venom_coding_api.suggestion.domain.SuggestionType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class SuggestionSummaryDTO {

    private Long id;
    private SuggestionType requestType;

    private String requestTypeLabel;
    private SuggestionStatus status;
    private String proposedTermName;
    private String species;
    private String scope;

    private String requestorRole;
    private String organisation;
    private String detailedDescription;
    private String clinicalReferences;
    private LocalDateTime submittedAt;
    // Term summary
    private Long termId;
    private String termName;
    // Requestor summary
    private UUID requestorPublicId;
    private String requestorDisplayName;

    private List<SuggestionAttachmentDTO> attachments;

    public SuggestionSummaryDTO() {
    }

    public SuggestionSummaryDTO(Long id, SuggestionType requestType, String requestTypeLabel, SuggestionStatus status, String proposedTermName, String species, String scope, String requestorRole, String organisation, String detailedDescription, String clinicalReferences, LocalDateTime submittedAt, Long termId, String termName, UUID requestorPublicId, String requestorDisplayName, List<SuggestionAttachmentDTO> attachments) {
        this.id = id;
        this.requestType = requestType;
        this.requestTypeLabel = requestTypeLabel;
        this.status = status;
        this.proposedTermName = proposedTermName;
        this.species = species;
        this.scope = scope;
        this.requestorRole = requestorRole;
        this.organisation = organisation;
        this.detailedDescription = detailedDescription;
        this.clinicalReferences = clinicalReferences;
        this.submittedAt = submittedAt;
        this.termId = termId;
        this.termName = termName;
        this.requestorPublicId = requestorPublicId;
        this.requestorDisplayName = requestorDisplayName;
        this.attachments = attachments;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SuggestionType getRequestType() {
        return requestType;
    }

    public void setRequestType(SuggestionType requestType) {
        this.requestType = requestType;
    }

    public String getRequestTypeLabel() {
        return requestTypeLabel;
    }

    public void setRequestTypeLabel(String requestTypeLabel) {
        this.requestTypeLabel = requestTypeLabel;
    }

    public SuggestionStatus getStatus() {
        return status;
    }

    public void setStatus(SuggestionStatus status) {
        this.status = status;
    }

    public String getProposedTermName() {
        return proposedTermName;
    }

    public void setProposedTermName(String proposedTermName) {
        this.proposedTermName = proposedTermName;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public Long getTermId() {
        return termId;
    }

    public void setTermId(Long termId) {
        this.termId = termId;
    }

    public String getTermName() {
        return termName;
    }

    public void setTermName(String termName) {
        this.termName = termName;
    }


    public UUID getRequestorPublicId() {
        return requestorPublicId;
    }

    public void setRequestorPublicId(UUID requestorPublicId) {
        this.requestorPublicId = requestorPublicId;
    }

    public String getRequestorDisplayName() {
        return requestorDisplayName;
    }

    public void setRequestorDisplayName(String requestorDisplayName) {
        this.requestorDisplayName = requestorDisplayName;
    }

    public String getRequestorRole() {
        return requestorRole;
    }

    public void setRequestorRole(String requestorRole) {
        this.requestorRole = requestorRole;
    }

    public String getOrganisation() {
        return organisation;
    }

    public void setOrganisation(String organisation) {
        this.organisation = organisation;
    }

    public String getDetailedDescription() {
        return detailedDescription;
    }

    public void setDetailedDescription(String detailedDescription) {
        this.detailedDescription = detailedDescription;
    }

    public String getClinicalReferences() {
        return clinicalReferences;
    }

    public void setClinicalReferences(String clinicalReferences) {
        this.clinicalReferences = clinicalReferences;
    }

    public List<SuggestionAttachmentDTO> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<SuggestionAttachmentDTO> attachments) {
        this.attachments = attachments;
    }

    @Override
    public String toString() {
        return "SuggestionSummaryDTO{" +
                "id=" + id +
                ", requestType=" + requestType +
                ", requestTypeLabel='" + requestTypeLabel + '\'' +
                ", status=" + status +
                ", proposedTermName='" + proposedTermName + '\'' +
                ", species='" + species + '\'' +
                ", scope='" + scope + '\'' +
                ", requestorRole='" + requestorRole + '\'' +
                ", organisation='" + organisation + '\'' +
                ", detailedDescription='" + detailedDescription + '\'' +
                ", clinicalReferences='" + clinicalReferences + '\'' +
                ", submittedAt=" + submittedAt +
                ", termId=" + termId +
                ", termName='" + termName + '\'' +
                ", requestorPublicId=" + requestorPublicId +
                ", requestorDisplayName='" + requestorDisplayName + '\'' +
                ", attachments=" + attachments +
                '}';
    }
}

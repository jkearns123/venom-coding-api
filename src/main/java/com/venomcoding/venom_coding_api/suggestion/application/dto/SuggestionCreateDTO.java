package com.venomcoding.venom_coding_api.suggestion.application.dto;

import com.venomcoding.venom_coding_api.suggestion.domain.SuggestionType;

import java.util.UUID;

public class SuggestionCreateDTO {

    private SuggestionType requestType;

    /**
     * Optional link to an existing term (for Amend / Inactivate).
     */
    private Long termId;

    private String proposedTermName;
    private String proposedCode;
    private String species;
    private String scope;

    private String requestorRole;
    private String organisation;

    private String detailedDescription;
    private String clinicalReferences;

    private UUID requestorUserId;

    public SuggestionType getRequestType() {
        return requestType;
    }

    public void setRequestType(SuggestionType requestType) {
        this.requestType = requestType;
    }

    public Long getTermId() {
        return termId;
    }

    public void setTermId(Long termId) {
        this.termId = termId;
    }

    public String getProposedTermName() {
        return proposedTermName;
    }

    public void setProposedTermName(String proposedTermName) {
        this.proposedTermName = proposedTermName;
    }

    public String getProposedCode() {
        return proposedCode;
    }

    public void setProposedCode(String proposedCode) {
        this.proposedCode = proposedCode;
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

    public UUID getRequestorUserId() {
        return requestorUserId;
    }

    public void setRequestorUserId(UUID requestorUserId) {
        this.requestorUserId = requestorUserId;
    }
}

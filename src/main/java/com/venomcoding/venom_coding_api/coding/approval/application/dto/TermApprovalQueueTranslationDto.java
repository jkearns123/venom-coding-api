package com.venomcoding.venom_coding_api.coding.approval.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TermApprovalQueueTranslationDto {

    @NotBlank
    @Size(max = 10)
    private String language; // e.g. en-GB, en-US

    @NotBlank
    @Size(max = 30)
    private String translationType; // e.g. Alias, Name, Synonym, Definition

    @NotBlank
    @Size(max = 255)
    private String translatedTerm;

    public TermApprovalQueueTranslationDto() {
    }

    public TermApprovalQueueTranslationDto(String language, String translationType, String translatedTerm) {
        this.language = language;
        this.translationType = translationType;
        this.translatedTerm = translatedTerm;
    }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getTranslationType() { return translationType; }
    public void setTranslationType(String translationType) { this.translationType = translationType; }

    public String getTranslatedTerm() { return translatedTerm; }
    public void setTranslatedTerm(String translatedTerm) { this.translatedTerm = translatedTerm; }
}

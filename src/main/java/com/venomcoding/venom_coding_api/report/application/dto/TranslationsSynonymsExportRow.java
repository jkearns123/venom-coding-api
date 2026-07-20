package com.venomcoding.venom_coding_api.report.application.dto;

public class TranslationsSynonymsExportRow {

    private long termId;
    private String referenceTermName;
    private String referenceTermLabelNamingConv;
    private String translatedLabel;
    private String labelType;
    private String culture;
    private String termLabelNamingConvention;

    public TranslationsSynonymsExportRow() {
    }

    public long getTermId() {
        return termId;
    }

    public void setTermId(long termId) {
        this.termId = termId;
    }

    public String getReferenceTermName() {
        return referenceTermName;
    }

    public void setReferenceTermName(String referenceTermName) {
        this.referenceTermName = referenceTermName;
    }

    public String getReferenceTermLabelNamingConv() {
        return referenceTermLabelNamingConv;
    }

    public void setReferenceTermLabelNamingConv(String referenceTermLabelNamingConv) {
        this.referenceTermLabelNamingConv = referenceTermLabelNamingConv;
    }

    public String getTranslatedLabel() {
        return translatedLabel;
    }

    public void setTranslatedLabel(String translatedLabel) {
        this.translatedLabel = translatedLabel;
    }

    public String getLabelType() {
        return labelType;
    }

    public void setLabelType(String labelType) {
        this.labelType = labelType;
    }

    public String getCulture() {
        return culture;
    }

    public void setCulture(String culture) {
        this.culture = culture;
    }

    public String getTermLabelNamingConvention() {
        return termLabelNamingConvention;
    }

    public void setTermLabelNamingConvention(String termLabelNamingConvention) {
        this.termLabelNamingConvention = termLabelNamingConvention;
    }
}

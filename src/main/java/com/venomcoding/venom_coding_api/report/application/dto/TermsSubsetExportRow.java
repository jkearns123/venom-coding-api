package com.venomcoding.venom_coding_api.report.application.dto;

public class TermsSubsetExportRow {

    private Long termId;
    private String termName;
    private Long subsetId;
    private String subsetName;

    public TermsSubsetExportRow() {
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

    public Long getSubsetId() {
        return subsetId;
    }

    public void setSubsetId(Long subsetId) {
        this.subsetId = subsetId;
    }

    public String getSubsetName() {
        return subsetName;
    }

    public void setSubsetName(String subsetName) {
        this.subsetName = subsetName;
    }
}

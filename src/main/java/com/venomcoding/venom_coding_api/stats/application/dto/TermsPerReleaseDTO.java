package com.venomcoding.venom_coding_api.stats.application.dto;

public class TermsPerReleaseDTO {
    private String releaseCode;
    private long termCount;

    public TermsPerReleaseDTO() {
    }

    public TermsPerReleaseDTO(String releaseCode, long termCount) {
        this.releaseCode = releaseCode;
        this.termCount = termCount;
    }

    public String getReleaseCode() {
        return releaseCode;
    }

    public void setReleaseCode(String releaseCode) {
        this.releaseCode = releaseCode;
    }

    public long getTermCount() {
        return termCount;
    }

    public void setTermCount(long termCount) {
        this.termCount = termCount;
    }
}

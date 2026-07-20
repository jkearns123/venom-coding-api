package com.venomcoding.venom_coding_api.stats.application.dto;

public class FastestGrowingSubsetDTO {
    private Long subsetId;
    private String subsetName;
    private long newTermsThisRelease;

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

    public long getNewTermsThisRelease() {
        return newTermsThisRelease;
    }

    public void setNewTermsThisRelease(long newTermsThisRelease) {
        this.newTermsThisRelease = newTermsThisRelease;
    }
}

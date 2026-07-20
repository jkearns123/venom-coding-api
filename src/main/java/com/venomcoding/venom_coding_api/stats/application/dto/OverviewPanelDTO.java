package com.venomcoding.venom_coding_api.stats.application.dto;

import java.util.List;

public class OverviewPanelDTO {

    private long totalUsers;
    private long newTermsAddedThisRelease;
    private List<TermsPerReleaseDTO> termsPerRelease;
    private double taxonomyMaturityPercent;
    private FastestGrowingSubsetDTO fastestGrowingSubset;

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getNewTermsAddedThisRelease() {
        return newTermsAddedThisRelease;
    }

    public void setNewTermsAddedThisRelease(long newTermsAddedThisRelease) {
        this.newTermsAddedThisRelease = newTermsAddedThisRelease;
    }

    public List<TermsPerReleaseDTO> getTermsPerRelease() {
        return termsPerRelease;
    }

    public void setTermsPerRelease(List<TermsPerReleaseDTO> termsPerRelease) {
        this.termsPerRelease = termsPerRelease;
    }

    public double getTaxonomyMaturityPercent() {
        return taxonomyMaturityPercent;
    }

    public void setTaxonomyMaturityPercent(double taxonomyMaturityPercent) {
        this.taxonomyMaturityPercent = taxonomyMaturityPercent;
    }

    public FastestGrowingSubsetDTO getFastestGrowingSubset() {
        return fastestGrowingSubset;
    }

    public void setFastestGrowingSubset(FastestGrowingSubsetDTO fastestGrowingSubset) {
        this.fastestGrowingSubset = fastestGrowingSubset;
    }
}

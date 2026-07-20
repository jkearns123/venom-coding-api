package com.venomcoding.venom_coding_api.stats.application.dto;

public class StatsDashboardDTO {
    private String latestReleaseCode;

    private OverviewPanelDTO overview;
    private DataQualityPanelDTO dataQuality;

    public String getLatestReleaseCode() {
        return latestReleaseCode;
    }

    public void setLatestReleaseCode(String latestReleaseCode) {
        this.latestReleaseCode = latestReleaseCode;
    }

    public OverviewPanelDTO getOverview() {
        return overview;
    }

    public void setOverview(OverviewPanelDTO overview) {
        this.overview = overview;
    }

    public DataQualityPanelDTO getDataQuality() {
        return dataQuality;
    }

    public void setDataQuality(DataQualityPanelDTO dataQuality) {
        this.dataQuality = dataQuality;
    }
}

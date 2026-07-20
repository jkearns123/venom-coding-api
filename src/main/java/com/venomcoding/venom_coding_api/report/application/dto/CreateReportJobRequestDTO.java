package com.venomcoding.venom_coding_api.report.application.dto;

public class CreateReportJobRequestDTO {

    private ReportType reportType;
    private ExportFormat format;

    public CreateReportJobRequestDTO() {
    }

    public ReportType getReportType() {
        return reportType;
    }

    public void setReportType(ReportType reportType) {
        this.reportType = reportType;
    }

    public ExportFormat getFormat() {
        return format;
    }

    public void setFormat(ExportFormat format) {
        this.format = format;
    }
}

package com.venomcoding.venom_coding_api.coding.application.dto;

import java.time.LocalDateTime;

public class ReleaseSummaryDTO {

    private String code;
    private String description;
    private LocalDateTime createdAt;

    public ReleaseSummaryDTO() {
    }

    public ReleaseSummaryDTO(String code, String description, LocalDateTime createdAt) {
        this.code = code;
        this.description = description;
        this.createdAt = createdAt;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

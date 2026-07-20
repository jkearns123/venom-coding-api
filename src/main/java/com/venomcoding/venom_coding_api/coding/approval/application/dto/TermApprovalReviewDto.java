package com.venomcoding.venom_coding_api.coding.approval.application.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class TermApprovalReviewDto {

    @NotNull(message = "reviewerUserId is required")
    private UUID reviewerUserId;

    // Optional — because not all actions need notes
    private String reviewNotes;

    public TermApprovalReviewDto() {
    }

    public UUID getReviewerUserId() {
        return reviewerUserId;
    }

    public void setReviewerUserId(UUID reviewerUserId) {
        this.reviewerUserId = reviewerUserId;
    }

    public String getReviewNotes() {
        return reviewNotes;
    }

    public void setReviewNotes(String reviewNotes) {
        this.reviewNotes = reviewNotes;
    }
}

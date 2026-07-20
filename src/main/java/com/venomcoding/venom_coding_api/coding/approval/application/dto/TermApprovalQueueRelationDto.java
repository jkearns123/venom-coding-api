package com.venomcoding.venom_coding_api.coding.approval.application.dto;

import jakarta.validation.constraints.NotNull;

public class TermApprovalQueueRelationDto {

    @NotNull
    private Long relationTypeId;

    @NotNull
    private Long linkedTermId;

    private String relationTypeName;
    private String linkedTermName;

    public TermApprovalQueueRelationDto() {
    }

    public TermApprovalQueueRelationDto(Long relationTypeId, Long linkedTermId, String relationTypeName, String linkedTermName) {
        this.relationTypeId = relationTypeId;
        this.linkedTermId = linkedTermId;
        this.relationTypeName = relationTypeName;
        this.linkedTermName = linkedTermName;
    }

    public Long getRelationTypeId() { return relationTypeId; }
    public void setRelationTypeId(Long relationTypeId) { this.relationTypeId = relationTypeId; }

    public Long getLinkedTermId() { return linkedTermId; }
    public void setLinkedTermId(Long linkedTermId) { this.linkedTermId = linkedTermId; }

    public String getRelationTypeName() {
        return relationTypeName;
    }

    public void setRelationTypeName(String relationTypeName) {
        this.relationTypeName = relationTypeName;
    }

    public String getLinkedTermName() {
        return linkedTermName;
    }

    public void setLinkedTermName(String linkedTermName) {
        this.linkedTermName = linkedTermName;
    }
}

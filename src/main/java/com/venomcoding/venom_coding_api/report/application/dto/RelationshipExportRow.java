package com.venomcoding.venom_coding_api.report.application.dto;

public class RelationshipExportRow {

    private long fromTermId;
    private String fromTermName;
    private String relationshipType;
    private long toTermId;
    private String toTermName;

    public RelationshipExportRow() {
    }

    public long getFromTermId() {
        return fromTermId;
    }

    public void setFromTermId(long fromTermId) {
        this.fromTermId = fromTermId;
    }

    public String getFromTermName() {
        return fromTermName;
    }

    public void setFromTermName(String fromTermName) {
        this.fromTermName = fromTermName;
    }

    public String getRelationshipType() {
        return relationshipType;
    }

    public void setRelationshipType(String relationshipType) {
        this.relationshipType = relationshipType;
    }

    public long getToTermId() {
        return toTermId;
    }

    public void setToTermId(long toTermId) {
        this.toTermId = toTermId;
    }

    public String getToTermName() {
        return toTermName;
    }

    public void setToTermName(String toTermName) {
        this.toTermName = toTermName;
    }
}

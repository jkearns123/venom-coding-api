package com.venomcoding.venom_coding_api.coding.presentation.dto;


public class TaxonomyDto {
    private Long speciesTermId;
    private String speciesTermName;

    private Long classId;
    private String classScientificName;

    private Long orderId;
    private String orderScientificName;

    private Long familyId;
    private String familyScientificName;

    private Long genusId;
    private String genusScientificName;

    private Long speciesNodeId;
    private String speciesScientificName;

    public Long getSpeciesTermId() {
        return speciesTermId;
    }

    public void setSpeciesTermId(Long speciesTermId) {
        this.speciesTermId = speciesTermId;
    }

    public String getSpeciesTermName() {
        return speciesTermName;
    }

    public void setSpeciesTermName(String speciesTermName) {
        this.speciesTermName = speciesTermName;
    }

    public Long getClassId() {
        return classId;
    }

    public void setClassId(Long classId) {
        this.classId = classId;
    }

    public String getClassScientificName() {
        return classScientificName;
    }

    public void setClassScientificName(String classScientificName) {
        this.classScientificName = classScientificName;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getOrderScientificName() {
        return orderScientificName;
    }

    public void setOrderScientificName(String orderScientificName) {
        this.orderScientificName = orderScientificName;
    }

    public Long getFamilyId() {
        return familyId;
    }

    public void setFamilyId(Long familyId) {
        this.familyId = familyId;
    }

    public String getFamilyScientificName() {
        return familyScientificName;
    }

    public void setFamilyScientificName(String familyScientificName) {
        this.familyScientificName = familyScientificName;
    }

    public Long getGenusId() {
        return genusId;
    }

    public void setGenusId(Long genusId) {
        this.genusId = genusId;
    }

    public String getGenusScientificName() {
        return genusScientificName;
    }

    public void setGenusScientificName(String genusScientificName) {
        this.genusScientificName = genusScientificName;
    }

    public Long getSpeciesNodeId() {
        return speciesNodeId;
    }

    public void setSpeciesNodeId(Long speciesNodeId) {
        this.speciesNodeId = speciesNodeId;
    }

    public String getSpeciesScientificName() {
        return speciesScientificName;
    }

    public void setSpeciesScientificName(String speciesScientificName) {
        this.speciesScientificName = speciesScientificName;
    }
}

package com.venomcoding.venom_coding_api.report.application.dto;

public class TermBreedSpeciesExportRow {
    private Long speciesId;
    private String speciesTermName;
    private Long breedId;
    private String breedTermName;

    public TermBreedSpeciesExportRow() {
    }

    public Long getSpeciesId() {
        return speciesId;
    }

    public void setSpeciesId(Long speciesId) {
        this.speciesId = speciesId;
    }

    public String getSpeciesTermName() {
        return speciesTermName;
    }

    public void setSpeciesTermName(String speciesTermName) {
        this.speciesTermName = speciesTermName;
    }

    public Long getBreedId() {
        return breedId;
    }

    public void setBreedId(Long breedId) {
        this.breedId = breedId;
    }

    public String getBreedTermName() {
        return breedTermName;
    }

    public void setBreedTermName(String breedTermName) {
        this.breedTermName = breedTermName;
    }
}

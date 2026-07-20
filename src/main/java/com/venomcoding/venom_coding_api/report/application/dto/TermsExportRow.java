package com.venomcoding.venom_coding_api.report.application.dto;

import java.time.LocalDateTime;

public class TermsExportRow {

    private long termId;
    private String name;
    private Integer active;
    private String firstReleaseCode;

    private Integer largeAnimal;
    private Integer smallAnimal;
    private Integer farm;
    private Integer exotics;
    private Integer equine;
    private Integer avian;
    private Integer labDiagnostic;

    private String releaseDescription;
    private LocalDateTime releaseCreatedAt;

    public TermsExportRow() {
    }

    private static Integer boolToInt(boolean value) {
        return value ? 1 : 0;
    }


    public void setActive(boolean active) {
        this.active = boolToInt(active);
    }

    public void setLargeAnimal(boolean largeAnimal) {
        this.largeAnimal = boolToInt(largeAnimal);
    }

    public void setSmallAnimal(boolean smallAnimal) {
        this.smallAnimal = boolToInt(smallAnimal);
    }

    public void setFarm(boolean farm) {
        this.farm = boolToInt(farm);
    }

    public void setExotics(boolean exotics) {
        this.exotics = boolToInt(exotics);
    }

    public void setEquine(boolean equine) {
        this.equine = boolToInt(equine);
    }

    public void setAvian(boolean avian) {
        this.avian = boolToInt(avian);
    }

    public void setLabDiagnostic(boolean labDiagnostic) {
        this.labDiagnostic = boolToInt(labDiagnostic);
    }


    public Long getTermId() {
        return termId;
    }

    public void setTermId(Long termId) {
        this.termId = termId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getActive() {
        return active;
    }

    public void setActive(Integer active) {
        this.active = active;
    }

    public String getFirstReleaseCode() {
        return firstReleaseCode;
    }

    public void setFirstReleaseCode(String firstReleaseCode) {
        this.firstReleaseCode = firstReleaseCode;
    }

    public Integer getLargeAnimal() {
        return largeAnimal;
    }

    public void setLargeAnimal(Integer largeAnimal) {
        this.largeAnimal = largeAnimal;
    }

    public Integer getSmallAnimal() {
        return smallAnimal;
    }

    public void setSmallAnimal(Integer smallAnimal) {
        this.smallAnimal = smallAnimal;
    }

    public Integer getFarm() {
        return farm;
    }

    public void setFarm(Integer farm) {
        this.farm = farm;
    }

    public Integer getExotics() {
        return exotics;
    }

    public void setExotics(Integer exotics) {
        this.exotics = exotics;
    }

    public Integer getEquine() {
        return equine;
    }

    public void setEquine(Integer equine) {
        this.equine = equine;
    }

    public Integer getAvian() {
        return avian;
    }

    public void setAvian(Integer avian) {
        this.avian = avian;
    }

    public Integer getLabDiagnostic() {
        return labDiagnostic;
    }

    public void setLabDiagnostic(Integer labDiagnostic) {
        this.labDiagnostic = labDiagnostic;
    }

    public String getReleaseDescription() {
        return releaseDescription;
    }

    public void setReleaseDescription(String releaseDescription) {
        this.releaseDescription = releaseDescription;
    }

    public LocalDateTime getReleaseCreatedAt() {
        return releaseCreatedAt;
    }

    public void setReleaseCreatedAt(LocalDateTime releaseCreatedAt) {
        this.releaseCreatedAt = releaseCreatedAt;
    }
}

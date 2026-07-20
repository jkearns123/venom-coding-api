package com.venomcoding.venom_coding_api.curatedpetmedication.application.dto;

import java.time.Instant;

public class CuratedPetMedicationReadDTO {
    private Long id;
    private String genericName;
    private String simplifiedAnglicizedPhoneticTranscription;
    private String americanPhoneticTranscription;
    private String internationalPhoneticAlphabet;
    private String drugOverview;
    private String possibleApplications;
    private String reportedModeOfAction;
    private String reportedAbsorptionProcessing;
    private String generalUseNotesPetOwners;
    private String inCaseOfOverdose;
    private String knownPossibleInteractions;
    private String possibleSideEffects;
    private String reportedCautionsLimitations;
    private String reportedDosageExamples;
    private String suggestedObservations;
    private Instant createdDate;
    private Instant lastModifiedDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGenericName() {
        return genericName;
    }

    public void setGenericName(String genericName) {
        this.genericName = genericName;
    }

    public String getSimplifiedAnglicizedPhoneticTranscription() {
        return simplifiedAnglicizedPhoneticTranscription;
    }

    public void setSimplifiedAnglicizedPhoneticTranscription(String simplifiedAnglicizedPhoneticTranscription) {
        this.simplifiedAnglicizedPhoneticTranscription = simplifiedAnglicizedPhoneticTranscription;
    }

    public String getAmericanPhoneticTranscription() {
        return americanPhoneticTranscription;
    }

    public void setAmericanPhoneticTranscription(String americanPhoneticTranscription) {
        this.americanPhoneticTranscription = americanPhoneticTranscription;
    }

    public String getInternationalPhoneticAlphabet() {
        return internationalPhoneticAlphabet;
    }

    public void setInternationalPhoneticAlphabet(String internationalPhoneticAlphabet) {
        this.internationalPhoneticAlphabet = internationalPhoneticAlphabet;
    }

    public String getDrugOverview() {
        return drugOverview;
    }

    public void setDrugOverview(String drugOverview) {
        this.drugOverview = drugOverview;
    }

    public String getPossibleApplications() {
        return possibleApplications;
    }

    public void setPossibleApplications(String possibleApplications) {
        this.possibleApplications = possibleApplications;
    }

    public String getReportedModeOfAction() {
        return reportedModeOfAction;
    }

    public void setReportedModeOfAction(String reportedModeOfAction) {
        this.reportedModeOfAction = reportedModeOfAction;
    }

    public String getReportedAbsorptionProcessing() {
        return reportedAbsorptionProcessing;
    }

    public void setReportedAbsorptionProcessing(String reportedAbsorptionProcessing) {
        this.reportedAbsorptionProcessing = reportedAbsorptionProcessing;
    }

    public String getGeneralUseNotesPetOwners() {
        return generalUseNotesPetOwners;
    }

    public void setGeneralUseNotesPetOwners(String generalUseNotesPetOwners) {
        this.generalUseNotesPetOwners = generalUseNotesPetOwners;
    }

    public String getInCaseOfOverdose() {
        return inCaseOfOverdose;
    }

    public void setInCaseOfOverdose(String inCaseOfOverdose) {
        this.inCaseOfOverdose = inCaseOfOverdose;
    }

    public String getKnownPossibleInteractions() {
        return knownPossibleInteractions;
    }

    public void setKnownPossibleInteractions(String knownPossibleInteractions) {
        this.knownPossibleInteractions = knownPossibleInteractions;
    }

    public String getPossibleSideEffects() {
        return possibleSideEffects;
    }

    public void setPossibleSideEffects(String possibleSideEffects) {
        this.possibleSideEffects = possibleSideEffects;
    }

    public String getReportedCautionsLimitations() {
        return reportedCautionsLimitations;
    }

    public void setReportedCautionsLimitations(String reportedCautionsLimitations) {
        this.reportedCautionsLimitations = reportedCautionsLimitations;
    }

    public String getReportedDosageExamples() {
        return reportedDosageExamples;
    }

    public void setReportedDosageExamples(String reportedDosageExamples) {
        this.reportedDosageExamples = reportedDosageExamples;
    }

    public String getSuggestedObservations() {
        return suggestedObservations;
    }

    public void setSuggestedObservations(String suggestedObservations) {
        this.suggestedObservations = suggestedObservations;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }
}

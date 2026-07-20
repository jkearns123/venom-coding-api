package com.venomcoding.venom_coding_api.curatedpetmedication.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CuratedPetMedicationCreateUpdateDTO {
    @NotBlank
    @Size(max = 255)
    private String genericName;

    @Size(max = 255)
    private String simplifiedAnglicizedPhoneticTranscription;

    @Size(max = 255)
    private String americanPhoneticTranscription;

    @Size(max = 255)
    private String internationalPhoneticAlphabet;

    @Size(max = 10000)
    private String drugOverview;

    @Size(max = 6000)
    private String possibleApplications;

    @Size(max = 6000)
    private String reportedModeOfAction;

    @Size(max = 6000)
    private String reportedAbsorptionProcessing;

    @Size(max = 6000)
    private String generalUseNotesPetOwners;

    @Size(max = 6000)
    private String inCaseOfOverdose;

    @Size(max = 6000)
    private String knownPossibleInteractions;

    @Size(max = 6000)
    private String possibleSideEffects;

    @Size(max = 6000)
    private String reportedCautionsLimitations;

    @Size(max = 40000)
    private String reportedDosageExamples;

    @Size(max = 15000)
    private String suggestedObservations;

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
}

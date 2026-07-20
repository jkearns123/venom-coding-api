package com.venomcoding.venom_coding_api.curatedpetmedication.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Table(name = "curated_pet_medication")
public class CuratedPetMedication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "generic_name", length = 255)
    private String genericName;

    @Column(name = "simplified_anglicized_phonetic_transcription", length = 255)
    private String simplifiedAnglicizedPhoneticTranscription;

    @Column(name = "american_phonetic_transcription", length = 255)
    private String americanPhoneticTranscription;

    @Column(name = "international_phonetic_alphabet", length = 255)
    private String internationalPhoneticAlphabet;

    @Column(name = "drug_overview", length = 10000)
    private String drugOverview;

    @Column(name = "possible_applications", length = 6000)
    private String possibleApplications;

    @Column(name = "reported_mode_of_action", length = 6000)
    private String reportedModeOfAction;

    @Column(name = "reported_absorption_processing", length = 6000)
    private String reportedAbsorptionProcessing;

    @Column(name = "general_use_notes_pet_owners", length = 6000)
    private String generalUseNotesPetOwners;

    @Column(name = "in_case_of_overdose", length = 6000)
    private String inCaseOfOverdose;

    @Column(name = "known_possible_interactions", length = 6000)
    private String knownPossibleInteractions;

    @Column(name = "possible_side_effects", length = 6000)
    private String possibleSideEffects;

    @Column(name = "reported_cautions_limitations", length = 6000)
    private String reportedCautionsLimitations;

    @Column(name = "reported_dosage_examples", length = 40000)
    private String reportedDosageExamples;

    @Column(name = "suggested_observations", length = 15000)
    private String suggestedObservations;

    @CreationTimestamp
    @Column(name = "created_date", updatable = false)
    private Instant createdDate;

    @UpdateTimestamp
    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    public CuratedPetMedication() {
    }

    public CuratedPetMedication(Long id, String genericName, String simplifiedAnglicizedPhoneticTranscription, String americanPhoneticTranscription, String internationalPhoneticAlphabet, String drugOverview, String possibleApplications, String reportedModeOfAction, String reportedAbsorptionProcessing, String generalUseNotesPetOwners, String inCaseOfOverdose, String knownPossibleInteractions, String possibleSideEffects, String reportedCautionsLimitations, String reportedDosageExamples, String suggestedObservations, Instant createdDate, Instant lastModifiedDate) {
        this.id = id;
        this.genericName = genericName;
        this.simplifiedAnglicizedPhoneticTranscription = simplifiedAnglicizedPhoneticTranscription;
        this.americanPhoneticTranscription = americanPhoneticTranscription;
        this.internationalPhoneticAlphabet = internationalPhoneticAlphabet;
        this.drugOverview = drugOverview;
        this.possibleApplications = possibleApplications;
        this.reportedModeOfAction = reportedModeOfAction;
        this.reportedAbsorptionProcessing = reportedAbsorptionProcessing;
        this.generalUseNotesPetOwners = generalUseNotesPetOwners;
        this.inCaseOfOverdose = inCaseOfOverdose;
        this.knownPossibleInteractions = knownPossibleInteractions;
        this.possibleSideEffects = possibleSideEffects;
        this.reportedCautionsLimitations = reportedCautionsLimitations;
        this.reportedDosageExamples = reportedDosageExamples;
        this.suggestedObservations = suggestedObservations;
        this.createdDate = createdDate;
        this.lastModifiedDate = lastModifiedDate;
    }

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

    @Override
    public String toString() {
        return "CuratedPetMedication{" +
                "id=" + id +
                ", genericName='" + genericName + '\'' +
                ", simplifiedAnglicizedPhoneticTranscription='" + simplifiedAnglicizedPhoneticTranscription + '\'' +
                ", americanPhoneticTranscription='" + americanPhoneticTranscription + '\'' +
                ", internationalPhoneticAlphabet='" + internationalPhoneticAlphabet + '\'' +
                ", drugOverview='" + drugOverview + '\'' +
                ", possibleApplications='" + possibleApplications + '\'' +
                ", reportedModeOfAction='" + reportedModeOfAction + '\'' +
                ", reportedAbsorptionProcessing='" + reportedAbsorptionProcessing + '\'' +
                ", generalUseNotesPetOwners='" + generalUseNotesPetOwners + '\'' +
                ", inCaseOfOverdose='" + inCaseOfOverdose + '\'' +
                ", knownPossibleInteractions='" + knownPossibleInteractions + '\'' +
                ", possibleSideEffects='" + possibleSideEffects + '\'' +
                ", reportedCautionsLimitations='" + reportedCautionsLimitations + '\'' +
                ", reportedDosageExamples='" + reportedDosageExamples + '\'' +
                ", suggestedObservations='" + suggestedObservations + '\'' +
                ", createdDate=" + createdDate +
                ", lastModifiedDate=" + lastModifiedDate +
                '}';
    }
}

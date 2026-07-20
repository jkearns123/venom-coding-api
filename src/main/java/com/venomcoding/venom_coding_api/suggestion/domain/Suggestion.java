package com.venomcoding.venom_coding_api.suggestion.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.venomcoding.venom_coding_api.coding.domain.model.Term;
import com.venomcoding.venom_coding_api.user.domain.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "suggestion")
public class Suggestion {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "suggestionSeq")
    @SequenceGenerator(name = "suggestionSeq", sequenceName = "suggestion_seq", allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "term_id")
    @JsonIgnoreProperties({
            "firstRelease",
            "scopes",
            "subsets",
            "translations",
            "outgoingRelations",
            "incomingRelations"
    })
    private Term term;

    @Enumerated(EnumType.STRING)
    @Column(name = "request_type", nullable = false, length = 30)
    private SuggestionType requestType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private SuggestionStatus status = SuggestionStatus.SUBMITTED;

    @Column(name = "proposed_term_name", length = 255)
    private String proposedTermName;

    @Column(name = "species", length = 100)
    private String species;

    @Column(name = "scope", length = 150)
    private String scope;

    @Column(name = "requestor_role", length = 150)
    private String requestorRole;

    @Column(name = "organisation", length = 255)
    private String organisation;

    // LONG TEXT BUT STILL VARCHAR (UI limit e.g. 2000 chars)
    @Column(name = "detailed_description", nullable = false, length = 2000)
    private String detailedDescription;

    // LONG TEXT BUT STILL VARCHAR (UI limit e.g. 600 chars)
    @Column(name = "clinical_references", length = 600)
    private String clinicalReferences;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requestor_user_id")
    @JsonIgnoreProperties({"authorities"})
    private User requestor;

    @Column(name = "submitted_at", nullable = false)
    private LocalDateTime submittedAt = LocalDateTime.now();

    @OneToMany(mappedBy = "suggestion", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<SuggestionDocument> documents = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_by_user_id")
    @JsonIgnoreProperties({"authorities"})
    private User reviewedBy;

    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    @Column(name = "review_notes", length = 4000)
    private String reviewNotes;
    public Suggestion() {
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Term getTerm() {
        return term;
    }

    public void setTerm(Term term) {
        this.term = term;
    }

    public SuggestionType getRequestType() {
        return requestType;
    }

    public void setRequestType(SuggestionType requestType) {
        this.requestType = requestType;
    }

    public SuggestionStatus getStatus() {
        return status;
    }

    public void setStatus(SuggestionStatus status) {
        this.status = status;
    }

    public String getProposedTermName() {
        return proposedTermName;
    }

    public void setProposedTermName(String proposedTermName) {
        this.proposedTermName = proposedTermName;
    }


    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public String getRequestorRole() {
        return requestorRole;
    }

    public void setRequestorRole(String requestorRole) {
        this.requestorRole = requestorRole;
    }

    public String getOrganisation() {
        return organisation;
    }

    public void setOrganisation(String organisation) {
        this.organisation = organisation;
    }

    public String getDetailedDescription() {
        return detailedDescription;
    }

    public void setDetailedDescription(String detailedDescription) {
        this.detailedDescription = detailedDescription;
    }

    public String getClinicalReferences() {
        return clinicalReferences;
    }

    public void setClinicalReferences(String clinicalReferences) {
        this.clinicalReferences = clinicalReferences;
    }

    public User getRequestor() {
        return requestor;
    }

    public void setRequestor(User requestor) {
        this.requestor = requestor;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public Set<SuggestionDocument> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<SuggestionDocument> documents) {
        this.documents = documents;
    }

    public void addDocument(SuggestionDocument document) {
        documents.add(document);
        document.setSuggestion(this);
    }

    public void removeDocument(SuggestionDocument document) {
        documents.remove(document);
        document.setSuggestion(null);
    }

    public User getReviewedBy() {
        return reviewedBy;
    }

    public void setReviewedBy(User reviewedBy) {
        this.reviewedBy = reviewedBy;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(LocalDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public String getReviewNotes() {
        return reviewNotes;
    }

    public void setReviewNotes(String reviewNotes) {
        this.reviewNotes = reviewNotes;
    }
}

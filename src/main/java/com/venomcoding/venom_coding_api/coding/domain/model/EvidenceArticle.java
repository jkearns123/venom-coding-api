package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "evidence_article", schema = "venom_coding")
public class EvidenceArticle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // e.g. "Breed health", "General health", "Cardiovascular disorders"
    @Column(nullable = false, length = 100)
    private String category;

    // Paper title
    @Column(nullable = false, length = 500)
    private String title;

    // Full formatted citation string (authors, year, journal, etc.)
    @Column(nullable = false, length = 1000)
    private String citation;

    // DOI / URL / PDF link
    @Column(name = "reference_link", length = 1000)
    private String referenceLink;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;   // maps to DATE

    @Column(name = "end_date")
    private LocalDate endDate;     // nullable

    public EvidenceArticle() {
    }

    public EvidenceArticle(Long id, String category, String title, String citation, String referenceLink, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.category = category;
        this.title = title;
        this.citation = citation;
        this.referenceLink = referenceLink;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCitation() {
        return citation;
    }

    public void setCitation(String citation) {
        this.citation = citation;
    }

    public String getReferenceLink() {
        return referenceLink;
    }

    public void setReferenceLink(String referenceLink) {
        this.referenceLink = referenceLink;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}

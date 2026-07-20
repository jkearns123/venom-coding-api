package com.venomcoding.venom_coding_api.coding.approval.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "term_approval_queue_translation", schema = "venom_coding")
public class TermApprovalQueueTranslation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "approval_translation_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "approval_id", nullable = false)
    private TermApprovalQueue approval;

    @Column(name = "language", nullable = false, length = 10)
    private String language;

    @Column(name = "translation_type", nullable = false, length = 30)
    private String translationType;

    @Column(name = "translated_term", nullable = false, length = 255)
    private String translatedTerm;

    public TermApprovalQueueTranslation() {}

    public TermApprovalQueueTranslation(String language, String translationType, String translatedTerm) {
        this.language = language;
        this.translationType = translationType;
        this.translatedTerm = translatedTerm;
    }

    public Long getId() { return id; }

    public TermApprovalQueue getApproval() { return approval; }
    public void setApproval(TermApprovalQueue approval) { this.approval = approval; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getTranslationType() { return translationType; }
    public void setTranslationType(String translationType) { this.translationType = translationType; }

    public String getTranslatedTerm() { return translatedTerm; }
    public void setTranslatedTerm(String translatedTerm) { this.translatedTerm = translatedTerm; }

}

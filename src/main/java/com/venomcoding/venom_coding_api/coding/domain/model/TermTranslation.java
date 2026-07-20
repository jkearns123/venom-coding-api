package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "term_translation", schema = "venom_coding")
public class TermTranslation {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "termTranslationSeq")
    @SequenceGenerator(name = "termTranslationSeq", sequenceName = "term_translation_seq", allocationSize = 1)
    @Column(name = "term_translation_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "term_id", nullable = false)
    private Term term;

    @Column(name = "reference_term_name", length = 255)
    private String referenceTermName;

    @Column(name = "reference_term_label_naming_conv", length = 255)
    private String referenceTermLabelNamingConv;

    @Column(name = "translated_label", nullable = false, length = 255)
    private String translatedLabel;

    @Column(name = "label_type", nullable = false, length = 100)
    private String labelType;

    @Column(name = "culture", length = 20)
    private String culture;

    @Column(name = "naming_convention", length = 255)
    private String namingConvention;

    public TermTranslation() {
    }

    public TermTranslation(Long id, Term term, String referenceTermName, String referenceTermLabelNamingConv, String translatedLabel, String labelType, String culture, String namingConvention) {
        this.id = id;
        this.term = term;
        this.referenceTermName = referenceTermName;
        this.referenceTermLabelNamingConv = referenceTermLabelNamingConv;
        this.translatedLabel = translatedLabel;
        this.labelType = labelType;
        this.culture = culture;
        this.namingConvention = namingConvention;
    }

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

    public String getReferenceTermName() {
        return referenceTermName;
    }

    public void setReferenceTermName(String referenceTermName) {
        this.referenceTermName = referenceTermName;
    }

    public String getReferenceTermLabelNamingConv() {
        return referenceTermLabelNamingConv;
    }

    public void setReferenceTermLabelNamingConv(String referenceTermLabelNamingConv) {
        this.referenceTermLabelNamingConv = referenceTermLabelNamingConv;
    }

    public String getTranslatedLabel() {
        return translatedLabel;
    }

    public void setTranslatedLabel(String translatedLabel) {
        this.translatedLabel = translatedLabel;
    }

    public String getLabelType() {
        return labelType;
    }

    public void setLabelType(String labelType) {
        this.labelType = labelType;
    }

    public String getCulture() {
        return culture;
    }

    public void setCulture(String culture) {
        this.culture = culture;
    }

    public String getNamingConvention() {
        return namingConvention;
    }

    public void setNamingConvention(String namingConvention) {
        this.namingConvention = namingConvention;
    }
}

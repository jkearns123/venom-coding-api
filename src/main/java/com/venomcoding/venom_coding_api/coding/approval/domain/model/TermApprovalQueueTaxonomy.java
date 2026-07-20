package com.venomcoding.venom_coding_api.coding.approval.domain.model;

import com.venomcoding.venom_coding_api.coding.domain.model.Taxonomy;
import jakarta.persistence.*;

@Entity
@Table(name = "term_approval_queue_taxonomy", schema = "venom_coding")
public class TermApprovalQueueTaxonomy {
    @Id
    @Column(name = "approval_id")
    private Long approvalId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "approval_id")
    private TermApprovalQueue approval;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id")
    private Taxonomy classTaxonomy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Taxonomy orderTaxonomy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id")
    private Taxonomy familyTaxonomy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genus_id")
    private Taxonomy genusTaxonomy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "species_node_id")
    private Taxonomy speciesTaxonomy;

    @Column(name = "class_scientific_name", length = 255)
    private String classScientificName;

    @Column(name = "order_scientific_name", length = 255)
    private String orderScientificName;

    @Column(name = "family_scientific_name", length = 255)
    private String familyScientificName;

    @Column(name = "genus_scientific_name", length = 255)
    private String genusScientificName;

    @Column(name = "species_scientific_name", length = 255)
    private String speciesScientificName;
    public TermApprovalQueueTaxonomy() {
    }

    public Long getApprovalId() {
        return approvalId;
    }

    public TermApprovalQueue getApproval() {
        return approval;
    }

    public void setApproval(TermApprovalQueue approval) {
        this.approval = approval;
    }

    public Taxonomy getClassTaxonomy() {
        return classTaxonomy;
    }

    public void setClassTaxonomy(Taxonomy classTaxonomy) {
        this.classTaxonomy = classTaxonomy;
    }

    public Taxonomy getOrderTaxonomy() {
        return orderTaxonomy;
    }

    public void setOrderTaxonomy(Taxonomy orderTaxonomy) {
        this.orderTaxonomy = orderTaxonomy;
    }

    public Taxonomy getFamilyTaxonomy() {
        return familyTaxonomy;
    }

    public void setFamilyTaxonomy(Taxonomy familyTaxonomy) {
        this.familyTaxonomy = familyTaxonomy;
    }

    public Taxonomy getGenusTaxonomy() {
        return genusTaxonomy;
    }

    public void setGenusTaxonomy(Taxonomy genusTaxonomy) {
        this.genusTaxonomy = genusTaxonomy;
    }

    public Taxonomy getSpeciesTaxonomy() {
        return speciesTaxonomy;
    }

    public void setSpeciesTaxonomy(Taxonomy speciesTaxonomy) {
        this.speciesTaxonomy = speciesTaxonomy;
    }

    public String getClassScientificName() {
        return classScientificName;
    }

    public void setClassScientificName(String classScientificName) {
        this.classScientificName = classScientificName;
    }

    public String getOrderScientificName() {
        return orderScientificName;
    }

    public void setOrderScientificName(String orderScientificName) {
        this.orderScientificName = orderScientificName;
    }

    public String getFamilyScientificName() {
        return familyScientificName;
    }

    public void setFamilyScientificName(String familyScientificName) {
        this.familyScientificName = familyScientificName;
    }

    public String getGenusScientificName() {
        return genusScientificName;
    }

    public void setGenusScientificName(String genusScientificName) {
        this.genusScientificName = genusScientificName;
    }

    public String getSpeciesScientificName() {
        return speciesScientificName;
    }

    public void setSpeciesScientificName(String speciesScientificName) {
        this.speciesScientificName = speciesScientificName;
    }
}

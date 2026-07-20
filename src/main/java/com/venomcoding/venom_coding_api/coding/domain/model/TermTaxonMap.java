package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "term_taxon_map", schema = "venom_coding")
public class TermTaxonMap {

    @Id
    @Column(name = "term_id")
    private Long termId;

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

    public Long getTermId() {
        return termId;
    }

    public void setTermId(Long termId) {
        this.termId = termId;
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
}

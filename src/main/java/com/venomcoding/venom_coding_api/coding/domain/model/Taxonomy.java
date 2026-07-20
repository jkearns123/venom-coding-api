package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "taxonomy", schema = "venom_coding")
public class Taxonomy {

    @Id
    @Column(name = "taxonomy_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "taxon_rank_id", nullable = false)
    private TaxonRank rank;

    @Column(name = "scientific_name", nullable = false)
    private String scientificName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Taxonomy parent;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TaxonRank getRank() {
        return rank;
    }

    public void setRank(TaxonRank rank) {
        this.rank = rank;
    }

    public String getScientificName() {
        return scientificName;
    }

    public void setScientificName(String scientificName) {
        this.scientificName = scientificName;
    }

    public Taxonomy getParent() {
        return parent;
    }

    public void setParent(Taxonomy parent) {
        this.parent = parent;
    }
}

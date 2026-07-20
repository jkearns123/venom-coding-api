package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "taxon_rank", schema = "venom_coding")
public class TaxonRank {
    @Id
    @Column(name = "taxon_rank_id")
    private Long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;   // "class", "order", "family", "genus", "species"

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

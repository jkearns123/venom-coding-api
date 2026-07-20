package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "species_breed_map", schema = "venom_coding")
public class SpeciesBreedMap {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "species_breed_map_id")
    private Long id;

    @Column(name = "species_term_id", nullable = false)
    private Long speciesTermId;

    @Column(name = "breed_term_id")
    private Long breedTermId;   // FK to term.term_id

    public SpeciesBreedMap() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSpeciesTermId() {
        return speciesTermId;
    }

    public void setSpeciesTermId(Long speciesTermId) {
        this.speciesTermId = speciesTermId;
    }

    public Long getBreedTermId() {
        return breedTermId;
    }

    public void setBreedTermId(Long breedTermId) {
        this.breedTermId = breedTermId;
    }
}

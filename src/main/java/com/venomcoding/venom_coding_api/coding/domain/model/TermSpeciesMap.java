//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "term_species_map", schema = "venom_coding")
//public class TermSpeciesMap {
//
//    @Id
//    @Column(name = "term_id", nullable = false)
//    private Long termId;
//
//    // Link the PK to the Term association
//    @OneToOne(fetch = FetchType.LAZY, optional = false)
//    @MapsId // <- uses term.getId() to fill term_id
//    @JoinColumn(name = "term_id")
//    private Term term;
//
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "species_id", nullable = false,
//            foreignKey = @ForeignKey(name = "fk_tsm_species"))
//    private Species species;
//
//    public TermSpeciesMap() {
//    }
//
//    public TermSpeciesMap(Term term, Species species) {
//        this.term = term;
//        this.species = species;
//        this.termId = term != null ? term.getId() : null;
//    }
//
//    public Long getTermId() {
//        return termId;
//    }
//
//    public void setTermId(Long termId) {
//        this.termId = termId;
//    }
//
//    public Term getTerm() {
//        return term;
//    }
//
//    public void setTerm(Term term) {
//        this.term = term;
//    }
//
//    public Species getSpecies() {
//        return species;
//    }
//
//    public void setSpecies(Species species) {
//        this.species = species;
//    }
//}

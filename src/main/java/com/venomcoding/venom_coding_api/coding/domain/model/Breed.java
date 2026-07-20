//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "breed", schema = "venom_coding",
//        uniqueConstraints = @UniqueConstraint(name="uk_breed_species_name", columnNames = {"species_id","display_name"}))
//public class Breed {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne(optional = false, fetch = FetchType.LAZY)
//    @JoinColumn(name = "species_id", nullable = false,
//            foreignKey = @ForeignKey(name = "fk_breed_species"))
//    private Species species;
//
//    @Column(name = "display_name", nullable = false)
//    private String displayName;
//
//    public Breed() {
//    }
//
//    public Breed(Long id, Species species, String displayName) {
//        this.id = id;
//        this.species = species;
//        this.displayName = displayName;
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public Species getSpecies() {
//        return species;
//    }
//
//    public void setSpecies(Species species) {
//        this.species = species;
//    }
//
//    public String getDisplayName() {
//        return displayName;
//    }
//
//    public void setDisplayName(String displayName) {
//        this.displayName = displayName;
//    }
//
//    @Override
//    public String toString() {
//        return "Breed{" +
//                "id=" + id +
//                ", species=" + species +
//                ", displayName='" + displayName + '\'' +
//                '}';
//    }
//}

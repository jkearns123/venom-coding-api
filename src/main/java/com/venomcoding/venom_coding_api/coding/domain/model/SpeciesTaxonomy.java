//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "species_taxonomy", schema = "venom_coding")
//public class SpeciesTaxonomy {
//    @Id
//    @Column(name = "species_id")
//    private Long speciesId; // term_id for the species term
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "class_id")
//    private Taxon classTaxon;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "order_id")
//    private Taxon orderTaxon;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "family_id")
//    private Taxon familyTaxon;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "genus_id")
//    private Taxon genusTaxon;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "species_node_id")
//    private Taxon speciesNode;
//}

//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "breed_group_lut", schema = "venom_coding")
//public class BreedGroupLut {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "group_id", nullable = false)
//    private Long id;
//
//    @Column(name = "group_label", nullable = false)
//    private String name;
//
//    public BreedGroupLut() {
//    }
//
//    public BreedGroupLut(Long id, String name) {
//        this.id = id;
//        this.name = name;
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
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//}

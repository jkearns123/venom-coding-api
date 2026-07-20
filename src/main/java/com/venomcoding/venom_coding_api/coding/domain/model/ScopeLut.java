//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "scope_lut", schema = "venom_coding",
//        uniqueConstraints = @UniqueConstraint(name="uk_scope_key", columnNames = "scope_key"))
//public class ScopeLut {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "scope_id", nullable = false)
//    private Long id;
//
//    @Column(name = "scope_key", nullable = false)
//    private String key;
//
//    @Column(name = "scope_name", nullable = false)
//    private String name;
//
//    public ScopeLut() {
//    }
//
//    public ScopeLut(Long id, String key, String name) {
//        this.id = id;
//        this.key = key;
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
//    public String getKey() {
//        return key;
//    }
//
//    public void setKey(String key) {
//        this.key = key;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    @Override
//    public String toString() {
//        return "ScopeLut{" +
//                "id=" + id +
//                ", key='" + key + '\'' +
//                ", name='" + name + '\'' +
//                '}';
//    }
//}

//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "species", schema = "venom_coding",
//        uniqueConstraints = @UniqueConstraint(name="uk_species_display", columnNames = "display_name"))
//public class Species {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id; // Preloaded; no @GeneratedValue
//
//    @Column(name = "display_name", nullable = false)
//    private String displayName;
//
//    @Column(name = "part1")
//    private String part1;
//
//    @Column(name = "part2")
//    private String part2;
//
//    @Column(name = "is_domestic", nullable = false)
//    private boolean domestic;
//
//    public Species() {
//    }
//
//    public Species(Long id, String displayName, String part1, String part2, boolean domestic) {
//        this.id = id;
//        this.displayName = displayName;
//        this.part1 = part1;
//        this.part2 = part2;
//        this.domestic = domestic;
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
//    public String getDisplayName() {
//        return displayName;
//    }
//
//    public void setDisplayName(String displayName) {
//        this.displayName = displayName;
//    }
//
//    public String getPart1() {
//        return part1;
//    }
//
//    public void setPart1(String part1) {
//        this.part1 = part1;
//    }
//
//    public String getPart2() {
//        return part2;
//    }
//
//    public void setPart2(String part2) {
//        this.part2 = part2;
//    }
//
//    public boolean isDomestic() {
//        return domestic;
//    }
//
//    public void setDomestic(boolean domestic) {
//        this.domestic = domestic;
//    }
//
//    @Override
//    public String toString() {
//        return "Species{" +
//                "id=" + id +
//                ", displayName='" + displayName + '\'' +
//                ", part1='" + part1 + '\'' +
//                ", part2='" + part2 + '\'' +
//                ", domestic=" + domestic +
//                '}';
//    }
//}

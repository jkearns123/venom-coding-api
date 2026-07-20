//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "breed_group_map", schema = "venom_coding")
//public class BreedGroupMap {
//    @EmbeddedId
//    private BreedGroupMapKey id;
//
//    @MapsId("breedId")
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "breed_id", nullable = false, foreignKey = @ForeignKey(name = "fk_bgm_breed"))
//    private Breed breed;
//
//    @MapsId("groupId")
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "group_id", nullable = false, foreignKey = @ForeignKey(name = "fk_bgm_group"))
//    private BreedGroupLut group;
//
//    public BreedGroupMap() {
//    }
//
//    public BreedGroupMap(Breed breed, BreedGroupLut group) {
//        this.breed = breed;
//        this.group = group;
//        this.id = new BreedGroupMapKey(breed.getId(), group.getId());
//    }
//
//    public BreedGroupMapKey getId() {
//        return id;
//    }
//
//    public void setId(BreedGroupMapKey id) {
//        this.id = id;
//    }
//
//    public Breed getBreed() {
//        return breed;
//    }
//
//    public void setBreed(Breed breed) {
//        this.breed = breed;
//    }
//
//    public BreedGroupLut getGroup() {
//        return group;
//    }
//
//    public void setGroup(BreedGroupLut group) {
//        this.group = group;
//    }
//}

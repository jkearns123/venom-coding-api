//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "breed_type_map", schema = "venom_coding")
//public class BreedTypeMap {
//    @EmbeddedId
//    private BreedTypeMapKey id;
//
//    @MapsId("breedId")
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "breed_id", nullable = false, foreignKey = @ForeignKey(name = "fk_btm_breed"))
//    private Breed breed;
//
//    @MapsId("typeId")
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "type_id", nullable = false, foreignKey = @ForeignKey(name = "fk_btm_type"))
//    private BreedTypeLut type;
//
//    public BreedTypeMap() {
//    }
//
//    public BreedTypeMap(Breed breed, BreedTypeLut type) {
//        this.breed = breed;
//        this.type = type;
//        this.id = new BreedTypeMapKey(breed.getId(), type.getId());
//    }
//
//    public BreedTypeMapKey getId() {
//        return id;
//    }
//
//    public void setId(BreedTypeMapKey id) {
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
//    public BreedTypeLut getType() {
//        return type;
//    }
//
//    public void setType(BreedTypeLut type) {
//        this.type = type;
//    }
//}

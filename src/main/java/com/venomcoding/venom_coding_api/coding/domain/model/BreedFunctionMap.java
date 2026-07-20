//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "breed_function_map", schema = "venom_coding")
//public class BreedFunctionMap {
//    @EmbeddedId
//    private BreedFunctionMapKey id;
//
//    @MapsId("breedId")
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "breed_id", nullable = false, foreignKey = @ForeignKey(name = "fk_bfm_breed"))
//    private Breed breed;
//
//    @MapsId("functionId")
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "function_id", nullable = false, foreignKey = @ForeignKey(name = "fk_bfm_function"))
//    private BreedFunctionLut function;
//
//    public BreedFunctionMap() {
//    }
//
//    public BreedFunctionMap(Breed breed, BreedFunctionLut function) {
//        this.breed = breed;
//        this.function = function;
//        this.id = new BreedFunctionMapKey(breed.getId(), function.getId());
//    }
//
//    public BreedFunctionMapKey getId() {
//        return id;
//    }
//
//    public void setId(BreedFunctionMapKey id) {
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
//    public BreedFunctionLut getFunction() {
//        return function;
//    }
//
//    public void setFunction(BreedFunctionLut function) {
//        this.function = function;
//    }
//}

//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Embeddable;
//
//import java.io.Serializable;
//import java.util.Objects;
//
//@Embeddable
//public class BreedTypeMapKey implements Serializable {
//    @Column(name = "breed_id")
//    private Long breedId;
//    @Column(name = "type_id")
//    private Long typeId;
//
//    public BreedTypeMapKey() {
//    }
//
//    public BreedTypeMapKey(Long breedId, Long typeId) {
//        this.breedId = breedId;
//        this.typeId = typeId;
//    }
//
//    public Long getBreedId() {
//        return breedId;
//    }
//
//    public void setBreedId(Long breedId) {
//        this.breedId = breedId;
//    }
//
//    public Long getTypeId() {
//        return typeId;
//    }
//
//    public void setTypeId(Long typeId) {
//        this.typeId = typeId;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof BreedTypeMapKey k)) return false;
//        return Objects.equals(breedId, k.breedId) && Objects.equals(typeId, k.typeId);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(breedId, typeId);
//    }
//}

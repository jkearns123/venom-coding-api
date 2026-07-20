//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Embeddable;
//
//import java.io.Serializable;
//import java.util.Objects;
//
//@Embeddable
//public class BreedFunctionMapKey implements Serializable {
//
//    @Column(name = "breed_id")
//    private Long breedId;
//    @Column(name = "function_id")
//    private Long functionId;
//
//    public BreedFunctionMapKey() {
//    }
//
//    public BreedFunctionMapKey(Long breedId, Long functionId) {
//        this.breedId = breedId;
//        this.functionId = functionId;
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
//    public Long getFunctionId() {
//        return functionId;
//    }
//
//    public void setFunctionId(Long functionId) {
//        this.functionId = functionId;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof BreedFunctionMapKey k)) return false;
//        return Objects.equals(breedId, k.breedId) && Objects.equals(functionId, k.functionId);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(breedId, functionId);
//    }
//}

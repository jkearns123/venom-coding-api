//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Embeddable;
//
//import java.util.Objects;
//
//@Embeddable
//public class BreedGroupMapKey {
//
//    @Column(name = "breed_id")
//    private Long breedId;
//    @Column(name = "group_id")
//    private Long groupId;
//
//    public BreedGroupMapKey() {
//    }
//
//    public BreedGroupMapKey(Long breedId, Long groupId) {
//        this.breedId = breedId;
//        this.groupId = groupId;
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
//    public Long getGroupId() {
//        return groupId;
//    }
//
//    public void setGroupId(Long groupId) {
//        this.groupId = groupId;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof BreedGroupMapKey k)) return false;
//        return Objects.equals(breedId, k.breedId) && Objects.equals(groupId, k.groupId);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(breedId, groupId);
//    }
//}

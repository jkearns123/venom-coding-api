//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Embeddable;
//
//import java.io.Serializable;
//import java.util.Objects;
//
//@Embeddable
//public class TermRelationKey implements Serializable {
//    @Column(name = "from_term_id")
//    private Long fromId;
//    @Column(name = "rel_type_id")
//    private Long relTypeId;
//    @Column(name = "to_term_id")
//    private Long toId;
//
//    public TermRelationKey() {
//    }
//
//    public TermRelationKey(Long fromId, Long relTypeId, Long toId) {
//        this.fromId = fromId;
//        this.relTypeId = relTypeId;
//        this.toId = toId;
//    }
//
//    public Long getFromId() {
//        return fromId;
//    }
//
//    public void setFromId(Long fromId) {
//        this.fromId = fromId;
//    }
//
//    public Long getRelTypeId() {
//        return relTypeId;
//    }
//
//    public void setRelTypeId(Long relTypeId) {
//        this.relTypeId = relTypeId;
//    }
//
//    public Long getToId() {
//        return toId;
//    }
//
//    public void setToId(Long toId) {
//        this.toId = toId;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof TermRelationKey k)) return false;
//        return Objects.equals(fromId, k.fromId) && Objects.equals(relTypeId, k.relTypeId) && Objects.equals(toId, k.toId);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(fromId, relTypeId, toId);
//    }
//}

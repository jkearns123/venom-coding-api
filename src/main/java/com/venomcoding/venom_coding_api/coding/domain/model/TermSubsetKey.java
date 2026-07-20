//package com.venomcoding.venom_coding_api.coding.domain.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Embeddable;
//
//import java.io.Serializable;
//import java.util.Objects;
//
//@Embeddable
//public class TermSubsetKey implements Serializable {
//    @Column(name = "term_id")
//    private Long termId;
//    @Column(name = "subset_id")
//    private Long subsetId;
//
//    public TermSubsetKey() {
//    }
//
//    public TermSubsetKey(Long termId, Long subsetId) {
//        this.termId = termId;
//        this.subsetId = subsetId;
//    }
//
//    public Long getTermId() {
//        return termId;
//    }
//
//    public void setTermId(Long termId) {
//        this.termId = termId;
//    }
//
//    public Long getSubsetId() {
//        return subsetId;
//    }
//
//    public void setSubsetId(Long subsetId) {
//        this.subsetId = subsetId;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof TermSubsetKey that)) return false;
//        return Objects.equals(termId, that.termId) && Objects.equals(subsetId, that.subsetId);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(termId, subsetId);
//    }
//}

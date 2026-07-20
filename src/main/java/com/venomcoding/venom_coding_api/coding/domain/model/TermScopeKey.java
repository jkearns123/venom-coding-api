package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class TermScopeKey implements Serializable {
    @Column(name = "term_id")
    private Long termId;
    @Column(name = "scope_id")
    private Long scopeId;

    public TermScopeKey() {
    }

    public TermScopeKey(Long termId, Long scopeId) {
        this.termId = termId;
        this.scopeId = scopeId;
    }

    public Long getTermId() {
        return termId;
    }

    public void setTermId(Long termId) {
        this.termId = termId;
    }

    public Long getScopeId() {
        return scopeId;
    }

    public void setScopeId(Long scopeId) {
        this.scopeId = scopeId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TermScopeKey that)) return false;
        return Objects.equals(termId, that.termId) && Objects.equals(scopeId, that.scopeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(termId, scopeId);
    }
}

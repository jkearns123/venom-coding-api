package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "release", schema = "venom_coding")
public class Release {

    @Id
    @Column(name = "release_code", length = 10)
    private String code;

    @Column(name = "description", nullable = false, length = 500)
    private String description;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "firstRelease", fetch = FetchType.LAZY)
    private Set<Term> terms;

    public Release() {
    }

    public Release(String code, String description, Set<Term> terms) {
        this.code = code;
        this.description = description;
        this.terms = terms;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Set<Term> getTerms() {
        return terms;
    }

    public void setTerms(Set<Term> terms) {
        this.terms = terms;
    }
}

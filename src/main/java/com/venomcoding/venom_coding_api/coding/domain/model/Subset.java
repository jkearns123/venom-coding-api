package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "subset", schema = "venom_coding")
public class Subset {

    @Id
    @Column(name = "subset_id")
    private Long id;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @ManyToMany(mappedBy = "subsets")
    private Set<Term> terms;

    public Subset() {
    }

    public Subset(Long id, String name, Set<Term> terms) {
        this.id = id;
        this.name = name;
        this.terms = terms;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Term> getTerms() {
        return terms;
    }

    public void setTerms(Set<Term> terms) {
        this.terms = terms;
    }
}

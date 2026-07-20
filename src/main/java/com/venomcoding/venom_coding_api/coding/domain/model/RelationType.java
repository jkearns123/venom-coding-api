package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "relation_type", schema = "venom_coding")
public class RelationType {
    @Id
    @Column(name = "relation_type_id")
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 100)
    private String name;

    @OneToMany(mappedBy = "relationType", fetch = FetchType.LAZY)
    private Set<TermRelation> relations;

    public RelationType() {
    }

    public RelationType(Long id, String name, Set<TermRelation> relations) {
        this.id = id;
        this.name = name;
        this.relations = relations;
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

    public Set<TermRelation> getRelations() {
        return relations;
    }

    public void setRelations(Set<TermRelation> relations) {
        this.relations = relations;
    }
}

package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "term_relation", schema = "venom_coding")
public class TermRelation {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "termRelationSeq")
    @SequenceGenerator(name = "termRelationSeq", sequenceName = "term_relation_seq", allocationSize = 1)
    @Column(name = "term_relation_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_term_id", nullable = false)
    private Term fromTerm;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_term_id", nullable = false)
    private Term toTerm;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "relation_type_id", nullable = false)
    private RelationType relationType;

    public TermRelation() {
    }

    public TermRelation(Long id, Term fromTerm, Term toTerm, RelationType relationType) {
        this.id = id;
        this.fromTerm = fromTerm;
        this.toTerm = toTerm;
        this.relationType = relationType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Term getFromTerm() {
        return fromTerm;
    }

    public void setFromTerm(Term fromTerm) {
        this.fromTerm = fromTerm;
    }

    public Term getToTerm() {
        return toTerm;
    }

    public void setToTerm(Term toTerm) {
        this.toTerm = toTerm;
    }

    public RelationType getRelationType() {
        return relationType;
    }

    public void setRelationType(RelationType relationType) {
        this.relationType = relationType;
    }
}

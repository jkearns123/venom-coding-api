package com.venomcoding.venom_coding_api.coding.approval.domain.model;

import com.venomcoding.venom_coding_api.coding.domain.model.RelationType;
import com.venomcoding.venom_coding_api.coding.domain.model.Term;
import jakarta.persistence.*;

@Entity
@Table(name = "term_approval_queue_relation", schema = "venom_coding")
public class TermApprovalQueueRelation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "approval_relation_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "approval_id", nullable = false)
    private TermApprovalQueue approval;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "relation_type_id", nullable = false)
    private RelationType relationType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "linked_term_id", nullable = false)
    private Term linkedTerm;

    public TermApprovalQueueRelation() {}

    public TermApprovalQueueRelation(RelationType relationType, Term linkedTerm) {
        this.relationType = relationType;
        this.linkedTerm = linkedTerm;
    }

    public Long getId() { return id; }

    public TermApprovalQueue getApproval() { return approval; }
    public void setApproval(TermApprovalQueue approval) { this.approval = approval; }

    public RelationType getRelationType() { return relationType; }
    public void setRelationType(RelationType relationType) { this.relationType = relationType; }

    public Term getLinkedTerm() { return linkedTerm; }
    public void setLinkedTerm(Term linkedTerm) { this.linkedTerm = linkedTerm; }
}

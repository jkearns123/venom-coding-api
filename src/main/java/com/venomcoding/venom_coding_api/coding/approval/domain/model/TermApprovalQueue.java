package com.venomcoding.venom_coding_api.coding.approval.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.venomcoding.venom_coding_api.coding.domain.model.Scope;
import com.venomcoding.venom_coding_api.coding.domain.model.Subset;
import com.venomcoding.venom_coding_api.user.domain.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "term_approval_queue", schema = "venom_coding")
public class TermApprovalQueue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "approval_id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", nullable = false, length = 10)
    private TermApprovalActionType actionType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TermApprovalStatus status;

    @Column(name = "term_id")
    private Long termId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "subset_id", nullable = false)
    private Subset subset;

    @Column(name = "proposed_name", length = 255)
    private String proposedName;

    @Column(name = "version", length = 10)
    private String version;

    @Column(name = "version_reason", length = 2000)
    private String versionReason;

    @ManyToMany
    @JoinTable(
            name = "term_approval_queue_scope",
            schema = "venom_coding",
            joinColumns = @JoinColumn(name = "approval_id"),
            inverseJoinColumns = @JoinColumn(name = "scope_id")
    )
    private Set<Scope> scopes = new HashSet<>();

    @OneToMany(mappedBy = "approval", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<TermApprovalQueueTranslation> translations = new HashSet<>();

    @OneToMany(mappedBy = "approval", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<TermApprovalQueueRelation> relationships = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_user_id", nullable = false)
    @JsonIgnoreProperties({"authorities"})
    private User createdBy;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_by_user_id")
    @JsonIgnoreProperties({"authorities"})
    private User reviewedBy;

    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    @Column(name = "review_notes", length = 4000)
    private String reviewNotes;

    @OneToOne(mappedBy = "approval", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private TermApprovalQueueTaxonomy taxonomy;

    public TermApprovalQueue() {}

    public void addTranslation(TermApprovalQueueTranslation t) {
        this.translations.add(t);
        t.setApproval(this);
    }

    public void addRelationship(TermApprovalQueueRelation r) {
        this.relationships.add(r);
        r.setApproval(this);
    }

    public Long getId() { return id; }

    public TermApprovalActionType getActionType() { return actionType; }
    public void setActionType(TermApprovalActionType actionType) { this.actionType = actionType; }

    public TermApprovalStatus getStatus() { return status; }
    public void setStatus(TermApprovalStatus status) { this.status = status; }

    public Long getTermId() { return termId; }
    public void setTermId(Long termId) { this.termId = termId; }

    public Subset getSubset() { return subset; }
    public void setSubset(Subset subset) { this.subset = subset; }

    public String getProposedName() { return proposedName; }
    public void setProposedName(String proposedName) { this.proposedName = proposedName; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getVersionReason() { return versionReason; }
    public void setVersionReason(String versionReason) { this.versionReason = versionReason; }

    public Set<Scope> getScopes() { return scopes; }
    public void setScopes(Set<Scope> scopes) { this.scopes = scopes; }

    public Set<TermApprovalQueueTranslation> getTranslations() { return translations; }
    public void setTranslations(Set<TermApprovalQueueTranslation> translations) { this.translations = translations; }

    public Set<TermApprovalQueueRelation> getRelationships() { return relationships; }
    public void setRelationships(Set<TermApprovalQueueRelation> relationships) { this.relationships = relationships; }

    public User getCreatedBy() { return createdBy; }
    public void setCreatedBy(User createdBy) { this.createdBy = createdBy; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public User getReviewedBy() { return reviewedBy; }
    public void setReviewedBy(User reviewedBy) { this.reviewedBy = reviewedBy; }

    public LocalDateTime getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(LocalDateTime reviewedAt) { this.reviewedAt = reviewedAt; }

    public String getReviewNotes() { return reviewNotes; }
    public void setReviewNotes(String reviewNotes) { this.reviewNotes = reviewNotes; }

    public TermApprovalQueueTaxonomy getTaxonomy() {
        return taxonomy;
    }

    public void setTaxonomy(TermApprovalQueueTaxonomy taxonomy) {
        this.taxonomy = taxonomy;
    }
}

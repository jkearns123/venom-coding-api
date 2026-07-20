package com.venomcoding.venom_coding_api.coding.domain.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "term", schema = "venom_coding")
public class Term {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "termSeqGen")
    @SequenceGenerator(name = "termSeqGen", sequenceName = "term_seq", allocationSize = 1)
    @Column(name = "term_id")
    private Long id;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "active", nullable = false)
    private boolean active;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "first_release_code")
    private Release firstRelease;

    @ManyToMany
    @JoinTable(
            name = "term_scope",
            schema = "venom_coding",
            joinColumns = @JoinColumn(name = "term_id"),
            inverseJoinColumns = @JoinColumn(name = "scope_id")
    )
    private Set<Scope> scopes;

    @ManyToMany
    @JoinTable(
            name = "term_subset",
            schema = "venom_coding",
            joinColumns = @JoinColumn(name = "term_id"),
            inverseJoinColumns = @JoinColumn(name = "subset_id")
    )
    private Set<Subset> subsets;

    @OneToMany(mappedBy = "term", fetch = FetchType.LAZY)
    private Set<TermTranslation> translations;

    @OneToMany(mappedBy = "fromTerm", fetch = FetchType.LAZY)
    private Set<TermRelation> outgoingRelations;

    @OneToMany(mappedBy = "toTerm", fetch = FetchType.LAZY)
    private Set<TermRelation> incomingRelations;

//    @OneToMany(mappedBy = "speciesTerm", fetch = FetchType.LAZY)
//    private Set<SpeciesBreedMap> speciesMappings;

//    @OneToMany(mappedBy = "breedTerm", fetch = FetchType.LAZY)
//    private Set<SpeciesBreedMap> breedMappings;

//    @OneToOne(mappedBy = "term", fetch = FetchType.LAZY)
//    private TermTaxonMap taxonMap;


    public Term() {
    }

    public Term(Long id, String name, boolean active, Release firstRelease, Set<Scope> scopes, Set<Subset> subsets, Set<TermTranslation> translations, Set<TermRelation> outgoingRelations, Set<TermRelation> incomingRelations) {
        this.id = id;
        this.name = name;
        this.active = active;
        this.firstRelease = firstRelease;
        this.scopes = scopes;
        this.subsets = subsets;
        this.translations = translations;
        this.outgoingRelations = outgoingRelations;
        this.incomingRelations = incomingRelations;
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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Release getFirstRelease() {
        return firstRelease;
    }

    public void setFirstRelease(Release firstRelease) {
        this.firstRelease = firstRelease;
    }

    public Set<Scope> getScopes() {
        return scopes;
    }

    public void setScopes(Set<Scope> scopes) {
        this.scopes = scopes;
    }

    public Set<Subset> getSubsets() {
        return subsets;
    }

    public void setSubsets(Set<Subset> subsets) {
        this.subsets = subsets;
    }

    public Set<TermTranslation> getTranslations() {
        return translations;
    }

    public void setTranslations(Set<TermTranslation> translations) {
        this.translations = translations;
    }

    public Set<TermRelation> getOutgoingRelations() {
        return outgoingRelations;
    }

    public void setOutgoingRelations(Set<TermRelation> outgoingRelations) {
        this.outgoingRelations = outgoingRelations;
    }

    public Set<TermRelation> getIncomingRelations() {
        return incomingRelations;
    }

    public void setIncomingRelations(Set<TermRelation> incomingRelations) {
        this.incomingRelations = incomingRelations;
    }
}

package com.venomcoding.venom_coding_api.stats.application.dto;

public class DataQualityPanelDTO {
    private long orphanTerms;
    private long speciesWithNoBreeds;
    private long breedsWithNoSpecies;

    private long duplicateTermNames;
    private long missingNamingConvention;
    private long missingReleaseCodes;

    private long termsNotActiveButStillReferenced;

    public long getOrphanTerms() {
        return orphanTerms;
    }

    public void setOrphanTerms(long orphanTerms) {
        this.orphanTerms = orphanTerms;
    }

    public long getSpeciesWithNoBreeds() {
        return speciesWithNoBreeds;
    }

    public void setSpeciesWithNoBreeds(long speciesWithNoBreeds) {
        this.speciesWithNoBreeds = speciesWithNoBreeds;
    }

    public long getBreedsWithNoSpecies() {
        return breedsWithNoSpecies;
    }

    public void setBreedsWithNoSpecies(long breedsWithNoSpecies) {
        this.breedsWithNoSpecies = breedsWithNoSpecies;
    }

    public long getDuplicateTermNames() {
        return duplicateTermNames;
    }

    public void setDuplicateTermNames(long duplicateTermNames) {
        this.duplicateTermNames = duplicateTermNames;
    }

    public long getMissingNamingConvention() {
        return missingNamingConvention;
    }

    public void setMissingNamingConvention(long missingNamingConvention) {
        this.missingNamingConvention = missingNamingConvention;
    }

    public long getMissingReleaseCodes() {
        return missingReleaseCodes;
    }

    public void setMissingReleaseCodes(long missingReleaseCodes) {
        this.missingReleaseCodes = missingReleaseCodes;
    }

    public long getTermsNotActiveButStillReferenced() {
        return termsNotActiveButStillReferenced;
    }

    public void setTermsNotActiveButStillReferenced(long termsNotActiveButStillReferenced) {
        this.termsNotActiveButStillReferenced = termsNotActiveButStillReferenced;
    }
}

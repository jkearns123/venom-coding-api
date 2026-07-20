package com.venomcoding.venom_coding_api.suggestion.domain;

public enum SuggestionType {
    ADD_NEW_TERM("Add new term"),
    AMEND_EXISTING("Amend existing term"),
    INACTIVATE("Inactivate term"),
    PORTAL_FUNCTIONALITY("Portal functionality"),     // e.g. “Feature request for the portal”
    DATA_QUALITY_ISSUE("Data Quality term"),       // e.g. “Duplicate codes / confusing wording”
    OTHER("Other term")                 // fallback / catch-all
    ;
    private final String displayLabel;
    SuggestionType(String displayLabel) {
        this.displayLabel = displayLabel;
    }

    public String getDisplayLabel() {
        return displayLabel;
    }


}

package com.venomcoding.venom_coding_api.coding.application.dto;

import java.util.List;

public class TermSearchCriteria {
    private String name;
    private Boolean activeOnly;
    private List<String> scopes;
    private List<String> subsets;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getActiveOnly() {
        return activeOnly;
    }

    public void setActiveOnly(Boolean activeOnly) {
        this.activeOnly = activeOnly;
    }

    public List<String> getScopes() {
        return scopes;
    }

    public void setScopes(List<String> scopes) {
        this.scopes = scopes;
    }

    public List<String> getSubsets() {
        return subsets;
    }

    public void setSubsets(List<String> subsets) {
        this.subsets = subsets;
    }
}

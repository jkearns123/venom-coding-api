package com.venomcoding.venom_coding_api.coding.application.dto;

import java.util.List;

public class TermSearchResultDto {
    private Long id;
    private String termName;
    private boolean active;
    private List<String> scopes;
    private List<String> subsets;

    public TermSearchResultDto() {
    }

    public TermSearchResultDto(Long id, String termName, boolean active, List<String> scopes, List<String> subsets) {
        this.id = id;
        this.termName = termName;
        this.active = active;
        this.scopes = scopes;
        this.subsets = subsets;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTermName() {
        return termName;
    }

    public void setTermName(String termName) {
        this.termName = termName;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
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

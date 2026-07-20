package com.venomcoding.venom_coding_api.coding.application.dto;

public class TaxonomyReadDto {

    private Long id;
    private Long parentId;
    private Long rankId;
    private String rankName;
    private String scientificName;

    public TaxonomyReadDto() {
    }

    public TaxonomyReadDto(Long id, Long parentId, Long rankId, String rankName, String scientificName) {
        this.id = id;
        this.parentId = parentId;
        this.rankId = rankId;
        this.rankName = rankName;
        this.scientificName = scientificName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Long getRankId() {
        return rankId;
    }

    public void setRankId(Long rankId) {
        this.rankId = rankId;
    }

    public String getRankName() {
        return rankName;
    }

    public void setRankName(String rankName) {
        this.rankName = rankName;
    }

    public String getScientificName() {
        return scientificName;
    }

    public void setScientificName(String scientificName) {
        this.scientificName = scientificName;
    }
}

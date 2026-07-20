package com.venomcoding.venom_coding_api.coding.application.dto;

public class RelationTypeDto {
    private Long id;
    private String name;

    public RelationTypeDto() {
    }

    public RelationTypeDto(Long id, String name) {
        this.id = id;
        this.name = name;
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
}

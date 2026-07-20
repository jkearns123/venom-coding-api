package com.venomcoding.venom_coding_api.suggestion.application.dto;

public class SuggestionAttachmentDTO {

    private Long id;

    private Long suggestionId;
    private String fileName;

    public SuggestionAttachmentDTO() {
    }

    public SuggestionAttachmentDTO(Long id, Long suggestionId, String fileName) {
        this.id = id;
        this.suggestionId = suggestionId;
        this.fileName = fileName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSuggestionId() {
        return suggestionId;
    }

    public void setSuggestionId(Long suggestionId) {
        this.suggestionId = suggestionId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

}

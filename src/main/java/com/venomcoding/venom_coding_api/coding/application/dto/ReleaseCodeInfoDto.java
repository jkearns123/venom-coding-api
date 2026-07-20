package com.venomcoding.venom_coding_api.coding.application.dto;

public class ReleaseCodeInfoDto {
    private String currentCode;
    private String nextCode;

    public ReleaseCodeInfoDto() {
    }

    public ReleaseCodeInfoDto(String currentCode, String nextCode) {
        this.currentCode = currentCode;
        this.nextCode = nextCode;
    }

    public String getCurrentCode() {
        return currentCode;
    }

    public void setCurrentCode(String currentCode) {
        this.currentCode = currentCode;
    }

    public String getNextCode() {
        return nextCode;
    }

    public void setNextCode(String nextCode) {
        this.nextCode = nextCode;
    }
}

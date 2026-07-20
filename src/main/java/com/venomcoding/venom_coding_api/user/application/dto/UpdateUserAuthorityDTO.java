package com.venomcoding.venom_coding_api.user.application.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateUserAuthorityDTO {

    @NotBlank
    private String authority;

    public UpdateUserAuthorityDTO() {
    }

    public UpdateUserAuthorityDTO(String authority) {
        this.authority = authority;
    }

    public String getAuthority() {
        return authority;
    }

    public void setAuthority(String authority) {
        this.authority = authority;
    }
}

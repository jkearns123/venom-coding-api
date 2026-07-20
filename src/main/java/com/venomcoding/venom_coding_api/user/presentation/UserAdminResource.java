package com.venomcoding.venom_coding_api.user.presentation;

import com.venomcoding.venom_coding_api.infrastructure.config.SecurityUtils;
import com.venomcoding.venom_coding_api.user.application.Auth0Service;
import com.venomcoding.venom_coding_api.user.application.UserService;
import com.venomcoding.venom_coding_api.user.application.dto.ReadUserDTO;
import com.venomcoding.venom_coding_api.user.application.dto.ReadUserManagementDTO;
import com.venomcoding.venom_coding_api.user.application.dto.UpdateUserAuthorityDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/venom/users")
public class UserAdminResource {

    private final UserService userService;
    private final Auth0Service auth0Service;

    public UserAdminResource(UserService userService, Auth0Service auth0Service) {
        this.userService = userService;
        this.auth0Service = auth0Service;
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @PutMapping("/{publicId}/authority")
    public ResponseEntity<ReadUserManagementDTO> updateUserAuthority(
            @PathVariable UUID publicId,
            @Valid @RequestBody UpdateUserAuthorityDTO request) {

        ReadUserManagementDTO dto =
                userService.updateUserAuthority(publicId, request.getAuthority());

        return ResponseEntity.ok(dto);
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @GetMapping("/search")
    public ResponseEntity<Page<ReadUserManagementDTO>> listUsers(
            @RequestParam(value = "q", required = false) String query,
            @PageableDefault(size = 20, sort = "lastName") Pageable pageable) {

        Page<ReadUserManagementDTO> result =
                userService.searchUsersForManagement(query, pageable);

        return ResponseEntity.ok(result);
    }

}

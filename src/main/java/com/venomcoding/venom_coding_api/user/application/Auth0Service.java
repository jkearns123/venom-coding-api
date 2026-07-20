package com.venomcoding.venom_coding_api.user.application;

import com.auth0.client.auth.AuthAPI;
import com.auth0.client.mgmt.ManagementAPI;
import com.auth0.client.mgmt.filter.FieldsFilter;
import com.auth0.exception.Auth0Exception;
import com.auth0.json.auth.TokenHolder;
import com.auth0.json.mgmt.users.User;
import com.auth0.net.Response;
import com.auth0.net.TokenRequest;
import com.venomcoding.venom_coding_api.infrastructure.config.SecurityUtils;
import com.venomcoding.venom_coding_api.user.application.dto.ReadUserDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class Auth0Service {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${okta.oauth2.client-id}")
    private String clientId;

    @Value("${okta.oauth2.client-secret}")
    private String clientSecret;

    @Value("${okta.oauth2.issuer}")
    private String domain;

    @Value("${application.auth0.role-admin-id}")
    private String roleAdminId;

    @Value("${application.auth0.role-user-id}")
    private String roleUserId;

    @Value("${application.auth0.role-guest-id}")
    private String roleGuestId;

    public void addAdminRoleToUser(ReadUserDTO readUserDTO) {
        if (readUserDTO.authorities().stream().noneMatch(role -> role.equals(SecurityUtils.ROLE_ADMIN))) {
            try {
                String accessToken = this.getAccessToken();
                assignRoleById(accessToken, readUserDTO.email(), readUserDTO.publicId(), roleAdminId);
            } catch (Auth0Exception a) {
                throw new UserException(String.format("not possible to assign %s to %s", roleAdminId, readUserDTO.publicId()));
            }
        }
    }

    private void assignRoleById(String accessToken, String email, UUID publicId, String roleIdToAdd) throws Auth0Exception {
        ManagementAPI mgmt = ManagementAPI.newBuilder(domain, accessToken).build();
        Response<List<User>> auth0userByEmail = mgmt.users().listByEmail(email, new FieldsFilter()).execute();
        User user = auth0userByEmail.getBody()
                .stream().findFirst()
                .orElseThrow(() -> new UserException(String.format("Cannot find user with public id %s", publicId)));
        mgmt.roles().assignUsers(roleIdToAdd, List.of(user.getId())).execute();
    }

    private String getAccessToken() throws Auth0Exception {
        AuthAPI authAPI = AuthAPI.newBuilder(domain, clientId, clientSecret).build();
        TokenRequest tokenRequest = authAPI.requestToken(domain + "api/v2/");
        TokenHolder holder = tokenRequest.execute().getBody();
        return holder.getAccessToken();
    }

    public void resendVerificationEmail(String email){
        try {
            String accessToken = getAccessToken();

            ManagementAPI mgmt = ManagementAPI.newBuilder(domain, accessToken).build();
            Response<List<User>> auth0Users = mgmt.users().listByEmail(email, new FieldsFilter()).execute();

            User user = auth0Users.getBody()
                    .stream()
                    .findFirst()
                    .orElse(null);

            if (user == null) {
                return;
            }

            String url = domain + "api/v2/jobs/verification-email";

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(accessToken);
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, String> body = Map.of("user_id", user.getId());

            HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

            restTemplate.exchange(url, HttpMethod.POST, entity, Void.class);
        } catch (Auth0Exception e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void updateUserRoleInAuth0(ReadUserDTO user, String newAuthority) {
        try {
            String accessToken = this.getAccessToken();
            ManagementAPI mgmt = ManagementAPI.newBuilder(domain, accessToken).build();

            // 1) Find Auth0 user by email
            User auth0User = mgmt.users()
                    .listByEmail(user.email(), new FieldsFilter())
                    .execute()
                    .getBody()
                    .stream()
                    .findFirst()
                    .orElseThrow(() -> new UserException("Cannot find Auth0 user for " + user.email()));

            String auth0UserId = auth0User.getId();

            // 1) remove all roles your app manages (admin/user/guest) to enforce single-role
            List<String> managedRoleIds = allManagedRoleIds();
            if (!managedRoleIds.isEmpty()) {
                mgmt.users().removeRoles(auth0UserId, managedRoleIds).execute();
            }

            // 2) assign the selected role
            String newRoleId = roleIdFor(newAuthority);
            mgmt.roles().assignUsers(newRoleId, List.of(auth0UserId)).execute();

        } catch (Auth0Exception e) {
            throw new UserException(
                    String.format("Failed to sync Auth0 role for user %s", user.email()), e
            );
        }
    }

    private String roleIdFor(String authority) {
        return switch (authority) {
            case SecurityUtils.ROLE_ADMIN -> roleAdminId;
            case SecurityUtils.ROLE_USER -> roleUserId;
            case SecurityUtils.ROLE_GUEST -> roleGuestId;
            default -> throw new UserException(
                    "Unsupported authority for Auth0: " + authority
            );
        };
    }

    private List<String> allManagedRoleIds() {
        return List.of(roleAdminId, roleUserId, roleGuestId)
                .stream()
                .filter(id -> id != null && !id.isBlank())
                .toList();
    }



}

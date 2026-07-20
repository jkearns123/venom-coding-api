package com.venomcoding.venom_coding_api.user.presentation;

import com.venomcoding.venom_coding_api.user.application.Auth0Service;
import com.venomcoding.venom_coding_api.user.application.UserService;
import com.venomcoding.venom_coding_api.user.application.dto.ReadUserDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.text.MessageFormat;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthResource {

    private final UserService userService;
    private final ClientRegistration registration;

    private final Auth0Service auth0Service;

    public AuthResource(UserService userService,
                        Auth0Service auth0Service,
                        ClientRegistrationRepository registrations) {
        this.userService = userService;
        this.auth0Service = auth0Service;

        // IMPORTANT: use the same registration id you already use in your app ("okta")
        this.registration = registrations.findByRegistrationId("okta");
        if (this.registration == null) {
            throw new IllegalStateException("No ClientRegistration found for registrationId='okta'. Check your spring.security.oauth2.client.registration configuration.");
        }
    }



    @GetMapping("/get-authenticated-user")
    public ResponseEntity<ReadUserDTO> getAuthenticatedUser(
            @AuthenticationPrincipal OAuth2User user, @RequestParam boolean forceResync) {
        if(user == null) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        } else {
            userService.syncWithIdp(user, forceResync);
            ReadUserDTO connectedUser = userService.getAuthenticatedUserFromSecurityContext();
            return new ResponseEntity<>(connectedUser, HttpStatus.OK);
        }
    }

    public record ResendVerificationRequest(@NotBlank @Email String email) {}

    @PostMapping("/resend-verification")
    public ResponseEntity<Void> resendVerification(@Valid @RequestBody ResendVerificationRequest req) {
        auth0Service.resendVerificationEmail(req.email());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(HttpServletRequest request) {
        String issuerUri = registration.getProviderDetails().getIssuerUri();
        String originUrl = request.getHeader(HttpHeaders.ORIGIN);
        Object[] params = {issuerUri, registration.getClientId(), originUrl};
        String logoutUrl = MessageFormat.format("{0}v2/logout?client_id={1}&returnTo={2}", params);
        request.getSession().invalidate();
        return ResponseEntity.ok().body(Map.of("logoutUrl", logoutUrl));
    }
}

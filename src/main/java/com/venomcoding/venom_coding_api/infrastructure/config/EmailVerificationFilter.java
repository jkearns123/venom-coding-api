package com.venomcoding.venom_coding_api.infrastructure.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;

@Component
public class EmailVerificationFilter extends OncePerRequestFilter {

    // Any endpoints that must be reachable even when email is NOT yet verified
    private static final Set<String> WHITELIST = Set.of("/api/auth/resend-verification", "/api/venom/evidence-article/search", "/api/committee-member/list");


    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String path = request.getRequestURI();
        // allow any request starting with a whitelisted prefix
        return WHITELIST.stream().anyMatch(path::startsWith);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated()) {
            Boolean emailVerified = resolveEmailVerifiedFlag(authentication);

            // STRICT: require email_verified == true
            if (!Boolean.TRUE.equals(emailVerified)) {
                //Instead of "throw new AccessDeniedException(...)"
                sendForbiddenResponse(request, response,
                        "Please verify your email address before using VeNom Coding.");
                return; // stop filter chain here
            }
        }

        filterChain.doFilter(request, response);
    }

    private void sendForbiddenResponse(HttpServletRequest request, HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json");

        // Keep the body similar to your usual error shape
        String body = """
        {
          "timestamp": "%s",
          "status": 403,
          "error": "Forbidden",
          "message": "%s",
          "path": "%s"
        }
        """.formatted(
                java.time.OffsetDateTime.now().toString(),
                message.replace("\"", "\\\""),
                request.getRequestURI()
        );

        response.getWriter().write(body);
        response.getWriter().flush();
    }

    private Boolean resolveEmailVerifiedFlag(Authentication authentication) {
        // For API calls using JWT (oauth2ResourceServer)
        if (authentication instanceof JwtAuthenticationToken jwtAuth) {
            return jwtAuth.getToken().getClaimAsBoolean("email_verified");
        }

        // For browser login using OIDC (oauth2Login)
        if (authentication instanceof OAuth2AuthenticationToken oauth2Auth) {
            Object flag = oauth2Auth.getPrincipal().getAttributes().get("email_verified");

            if (flag instanceof Boolean b) {
                return b;
            }
            if (flag != null) {
                return Boolean.valueOf(flag.toString());
            }
        }

        // No flag present → return null (we’ll treat it as "unknown", not auto-block)
        return null;
    }


}

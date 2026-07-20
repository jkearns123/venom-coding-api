package com.venomcoding.venom_coding_api.infrastructure.config;

import com.venomcoding.venom_coding_api.user.domain.Authority;
import com.venomcoding.venom_coding_api.user.domain.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SecurityUtils {

    public static final String ROLE_USER = "ROLE_USER";
    public static final String ROLE_ADMIN = "ROLE_ADMIN";
    public static final String ROLE_GUEST = "ROLE_GUEST";

    public static final String CLAIMS_NAMESPACE = "https://www.venomcoding.co.za/roles";

    public static User mapOauth2AttributesToUser(Map<String, Object> attributes) {
        User user = new User();
//        if (attributes == null) return user;
        String sub = String.valueOf(attributes.get("sub"));

        String username = null;

        if (attributes.get("preferred_username") != null) {
            username = ((String) attributes.get("preferred_username")).toLowerCase();
        }

        if (attributes.get("given_name") != null) {
            user.setFirstName(((String) attributes.get("given_name")));
        } else if ((attributes.get("nickname") != null)) {
            user.setFirstName(((String) attributes.get("nickname")));
        }

        if (attributes.get("family_name") != null) {
            user.setLastName(((String) attributes.get("family_name")));
        }

        if (attributes.get("email") != null) {
            user.setEmail(((String) attributes.get("email")));
        } else if (sub.contains("|") && (username != null && username.contains("@"))) {
            user.setEmail(username);
        } else {
            user.setEmail(sub);
        }

        if (attributes.get("picture") != null) {
            user.setImageUrl(((String) attributes.get("picture")));
        }

        if(attributes.get(CLAIMS_NAMESPACE) != null) {
            List<String> authoritiesRaw = (List<String>) attributes.get(CLAIMS_NAMESPACE);
            Set<Authority> authorities = authoritiesRaw.stream()
                    .map(authority -> {
                        Authority auth = new Authority();
                        auth.setName(authority);
                        return auth;
                    }).collect(Collectors.toSet());
            user.setAuthorities(authorities);
        }
        return user;
    }

    public static List<SimpleGrantedAuthority> extractAuthorityFromClaims(Map<String, Object> claims) {
        return mapRolesToGrantedAuthorities(getRolesFromClaims(claims));
    }

    private static Collection<String> getRolesFromClaims(Map<String, Object> claims) {
        return (List<String>) claims.get(CLAIMS_NAMESPACE);
    }

    private static List<SimpleGrantedAuthority> mapRolesToGrantedAuthorities(Collection<String> roles) {
        return roles.stream().filter(role -> role.startsWith("ROLE_")).map(SimpleGrantedAuthority::new).toList();
    }

    public static boolean hasCurrentUserAnyOfAuthorities(String ...authorities) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (authentication != null && getAuthorities(authentication)
                .anyMatch(authority -> Arrays.asList(authorities).contains(authority)));
    }

    private static Stream<String> getAuthorities(Authentication authentication) {
        Collection<? extends GrantedAuthority> authorities = authentication
                instanceof JwtAuthenticationToken jwtAuthenticationToken ?
                extractAuthorityFromClaims(jwtAuthenticationToken.getToken().getClaims()) : authentication.getAuthorities();
        return authorities.stream().map(GrantedAuthority::getAuthority);
    }



    public static Optional<String> getCurrentUserEmail() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) {
            return Optional.empty();
        }

        // 1) Resource server style: Bearer JWT (Authorization: Bearer <token>)
        if (authentication instanceof JwtAuthenticationToken jwt) {
            Map<String, Object> claims = jwt.getToken().getClaims();

            Object email = claims.get("email");
            if (email == null) {
                // if you ever store it in a namespaced claim:
                email = claims.get("https://www.venomcoding.co.za/email");
            }

            if (email != null) {
                return Optional.of(email.toString());
            }
        }

        // 2) Login flow: OAuth2 client (DefaultOAuth2User from Auth0)
        if (authentication instanceof OAuth2AuthenticationToken oauth) {
            OAuth2User oauthUser = oauth.getPrincipal();
            Map<String, Object> attributes = oauthUser.getAttributes();

            Object email = attributes.get("email");
            if (email == null) {
                // again, in case you ever move it to a namespaced claim
                email = attributes.get("https://www.venomcoding.co.za/email");
            }

            if (email != null) {
                return Optional.of(email.toString());
            }
        }

        // 3) Very last-ditch fallback: sometimes principal is literally a String (e.g. username)
        Object principal = authentication.getPrincipal();
        if (principal instanceof String s && s.contains("@")) {
            return Optional.of(s);
        }

        return Optional.empty();
    }

    public static boolean isCurrentUserEmailVerified() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        if (authentication instanceof JwtAuthenticationToken jwtAuth) {
            Boolean verified = jwtAuth.getToken().getClaimAsBoolean("email_verified");
            return Boolean.TRUE.equals(verified);
        }

        if (authentication instanceof OAuth2AuthenticationToken oauth2Auth) {
            Object flag = oauth2Auth.getPrincipal().getAttributes().get("email_verified");
            if (flag instanceof Boolean b) {
                return b;
            }
            if (flag != null) {
                return Boolean.valueOf(flag.toString());
            }
        }

        return false;
    }

}

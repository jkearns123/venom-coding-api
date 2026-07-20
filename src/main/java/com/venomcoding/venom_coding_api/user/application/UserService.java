package com.venomcoding.venom_coding_api.user.application;

import com.venomcoding.venom_coding_api.infrastructure.config.SecurityUtils;
import com.venomcoding.venom_coding_api.user.application.dto.ReadUserDTO;
import com.venomcoding.venom_coding_api.user.application.dto.ReadUserManagementDTO;
import com.venomcoding.venom_coding_api.user.domain.Authority;
import com.venomcoding.venom_coding_api.user.domain.User;
import com.venomcoding.venom_coding_api.user.mapper.UserMapper;
import com.venomcoding.venom_coding_api.user.repository.AuthorityRepository;
import com.venomcoding.venom_coding_api.user.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;

@Service
public class UserService {

    private static final String UPDATED_AT_KEY = "updated_at";
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final AuthorityRepository authorityRepository;
    private final Auth0Service auth0Service;

    private static final Set<String> ALLOWED_AUTHORITIES = Set.of(
            SecurityUtils.ROLE_USER,
            SecurityUtils.ROLE_ADMIN,
            SecurityUtils.ROLE_GUEST
    );

    public UserService(UserRepository userRepository, UserMapper userMapper, AuthorityRepository authorityRepository, Auth0Service auth0Service) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.authorityRepository = authorityRepository;
        this.auth0Service = auth0Service;
    }

    @Transactional(readOnly = true)
    public ReadUserDTO getAuthenticatedUserFromSecurityContext() {
        OAuth2User principal = (OAuth2User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = SecurityUtils.mapOauth2AttributesToUser(principal.getAttributes());
        return getByEmail(user.getEmail()).orElseThrow();
    }

    @Transactional(readOnly = true)
    public Optional<ReadUserDTO> getByEmail(String email) {
        Optional<User> oneByEmail = userRepository.findOneByEmail(email);
        return oneByEmail.map(userMapper::readUserDTOToUser);
    }

    public void syncWithIdp(OAuth2User oAuth2User, boolean forceResync) {
        Map<String, Object> attributes = oAuth2User.getAttributes();
        User user = SecurityUtils.mapOauth2AttributesToUser(attributes);
        Optional<User> existingUser = userRepository.findOneByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            if (attributes.get(UPDATED_AT_KEY) != null) {
                Instant lastModifiedDate = existingUser.orElseThrow().getLastModifiedDate();
                Instant idpModifiedDate;
                if (attributes.get(UPDATED_AT_KEY) instanceof Instant instant) {
                    idpModifiedDate = instant;
                } else {
                    idpModifiedDate = Instant.ofEpochSecond((Integer) attributes.get(UPDATED_AT_KEY));
                }
                if (idpModifiedDate.isAfter(lastModifiedDate) || forceResync) {
                    updateUser(user);
                }
            }
        } else {
            userRepository.saveAndFlush(user);
        }
    }

    @Transactional
    public ReadUserManagementDTO updateUserAuthority(UUID publicId, String authorityName) {
        if (authorityName == null || authorityName.isBlank()) {
            throw new UserException("Authority is required");
        }

        if (!ALLOWED_AUTHORITIES.contains(authorityName)) {
            throw new UserException("Unsupported authority: " + authorityName);
        }

        User user = userRepository.findOneByPublicId(publicId)
                .orElseThrow(() -> new UserException("User not found with publicId " + publicId));

        Authority authority = authorityRepository.findById(authorityName)
                .orElseThrow(() -> new UserException("Authority not found: " + authorityName));

        // single role per user
        if (user.getAuthorities() == null) {
            user.setAuthorities(new HashSet<>());
        } else {
            user.getAuthorities().clear();
        }
        user.getAuthorities().add(authority);

        userRepository.saveAndFlush(user);

        ReadUserManagementDTO managementDTO = userMapper.readUserManagementDTOToUser(user);
        ReadUserDTO readUserDTO = userMapper.readUserDTOToUser(user);

        auth0Service.updateUserRoleInAuth0(readUserDTO, authorityName);

        return managementDTO;
    }

    private void updateUser(User user) {
        Optional<User> userToUpdateOpt = userRepository.findOneByEmail(user.getEmail());
        if (userToUpdateOpt.isPresent()) {
            User userToUpdate = userToUpdateOpt.get();
            userToUpdate.setEmail(user.getEmail());
            userToUpdate.setFirstName(user.getFirstName());
            userToUpdate.setLastName(user.getLastName());
            userToUpdate.setAuthorities(user.getAuthorities());
            userToUpdate.setImageUrl(user.getImageUrl());
            userRepository.saveAndFlush(userToUpdate);
        }
    }

    public Optional<ReadUserDTO> getByPublicId(UUID publicId) {
        Optional<User> oneByPublicId = userRepository.findOneByPublicId(publicId);
        return oneByPublicId.map(userMapper::readUserDTOToUser);
    }

    @Transactional(readOnly = true)
    public Page<ReadUserManagementDTO> searchUsersForManagement(String query, Pageable pageable) {
        Page<User> page;

        if (query == null || query.isBlank()) {
            page = userRepository.findAll(pageable);
        } else {
            String q = query.trim();
            page = userRepository
                    .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                            q, q, q, pageable
                    );
        }

        return page.map(userMapper::readUserManagementDTOToUser);
    }


}

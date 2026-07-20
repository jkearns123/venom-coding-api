package com.venomcoding.venom_coding_api.committeemember.application;

import com.venomcoding.venom_coding_api.committeemember.domain.CommitteeMember;
import com.venomcoding.venom_coding_api.committeemember.repository.CommitteeMemberRepository;
import com.venomcoding.venom_coding_api.user.application.Auth0Service;
import com.venomcoding.venom_coding_api.user.application.UserService;
import com.venomcoding.venom_coding_api.user.application.dto.ReadUserDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class CommitteeMemberService {

    private final CommitteeMemberRepository committeeMemberRepository;
    private final UserService userService;
    private final Auth0Service auth0Service;

    public CommitteeMemberService(CommitteeMemberRepository committeeMemberRepository, UserService userService, Auth0Service auth0Service) {
        this.committeeMemberRepository = committeeMemberRepository;
        this.userService = userService;
        this.auth0Service = auth0Service;
    }

    @Transactional(readOnly = true)
    public CommitteeMember getByIdOrThrow(Long id) {
        return committeeMemberRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Committee Member not found with id: " + id));
    }

    @Transactional
    public void softDeleteById(Long id) {
        ReadUserDTO userConnected = userService.getAuthenticatedUserFromSecurityContext();
        CommitteeMember member = getByIdOrThrow(id);
        LocalDate today = LocalDate.now();

        // Only update if not already ended today or earlier
        if (member.getEndDate() == null || member.getEndDate().isAfter(today)) {
            member.endOn(today);
            committeeMemberRepository.save(member);
        }
    }

    @Transactional
    public CommitteeMember create(CommitteeMember committeeMember){
        ReadUserDTO userConnected = userService.getAuthenticatedUserFromSecurityContext();
        if (committeeMember.getStartDate() == null){
            committeeMember.setStartDate(LocalDate.now());
        }
        CommitteeMember saved = committeeMemberRepository.saveAndFlush(committeeMember);
        return saved;
    }

//    @Transactional(readOnly = true)
//    public List<CommitteeMember> getAllCommitteeMembers(){
//        ReadUserDTO userConnected = userService.getAuthenticatedUserFromSecurityContext();
//        return committeeMemberRepository.findAll();
//    }

    @Transactional(readOnly = true)
    public List<CommitteeMember> listActive() {
//        ReadUserDTO userConnected = userService.getAuthenticatedUserFromSecurityContext();
        return committeeMemberRepository.findActive(LocalDate.now());
    }

    @Transactional(readOnly = true)
    public List<CommitteeMember> listEnded() {
        ReadUserDTO userConnected = userService.getAuthenticatedUserFromSecurityContext();
        return committeeMemberRepository.findEnded(LocalDate.now());
    }


    @Transactional
    public CommitteeMember update(Long id, CommitteeMember updatedCommitteeMember) {
        CommitteeMember existingMember = getByIdOrThrow(id);

        existingMember.setCommitteeName(updatedCommitteeMember.getCommitteeName());
        existingMember.setCommitteeType(updatedCommitteeMember.getCommitteeType());
        existingMember.setDomain(updatedCommitteeMember.getDomain());
        existingMember.setRole(updatedCommitteeMember.getRole());
        existingMember.setRoleTitle(updatedCommitteeMember.getRoleTitle());
        existingMember.setHonorific(updatedCommitteeMember.getHonorific());
        existingMember.setFirstName(updatedCommitteeMember.getFirstName());
        existingMember.setLastName(updatedCommitteeMember.getLastName());
        existingMember.setOrgName(updatedCommitteeMember.getOrgName());
        existingMember.setTitleAtOrg(updatedCommitteeMember.getTitleAtOrg());
        existingMember.setEmail(updatedCommitteeMember.getEmail());
        existingMember.setContactPhone(updatedCommitteeMember.getContactPhone());
        existingMember.setLocation(updatedCommitteeMember.getLocation());
        existingMember.setWebsiteUrl(updatedCommitteeMember.getWebsiteUrl());

        return committeeMemberRepository.save(existingMember);
    }
}

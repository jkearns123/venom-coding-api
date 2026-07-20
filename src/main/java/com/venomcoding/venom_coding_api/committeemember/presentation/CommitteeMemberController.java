package com.venomcoding.venom_coding_api.committeemember.presentation;

import com.venomcoding.venom_coding_api.committeemember.application.CommitteeMemberService;
import com.venomcoding.venom_coding_api.committeemember.domain.CommitteeMember;
import com.venomcoding.venom_coding_api.infrastructure.config.SecurityUtils;
import com.venomcoding.venom_coding_api.user.application.UserService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/committee-member")
public class CommitteeMemberController {
    private final CommitteeMemberService committeeMemberService;
    private final Validator validator;
    private final UserService userService;

    public CommitteeMemberController(CommitteeMemberService committeeMemberService, Validator validator, UserService userService) {
        this.committeeMemberService = committeeMemberService;
        this.validator = validator;
        this.userService = userService;
    }


    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @PostMapping(value = "/create")
    public ResponseEntity<?> create(@RequestBody CommitteeMember committeeMember){
        Set<ConstraintViolation<CommitteeMember>> violations = validator.validate(committeeMember);

        if (!violations.isEmpty()) {
            String violationsJoined = violations.stream()
                    .map(violation -> violation.getPropertyPath() + " " + violation.getMessage())
                    .collect(Collectors.joining(";"));

            ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, violationsJoined);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
        } else {
            CommitteeMember saved = committeeMemberService.create(committeeMember);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        }
    }

    @GetMapping(value = "/list")
    public ResponseEntity<?> getAllCommitteeMembers(){
        return ResponseEntity.ok(committeeMemberService.listActive());
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCommitteeMember(@PathVariable Long id) {
        committeeMemberService.softDeleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCommitteeMember(@PathVariable Long id, @RequestBody CommitteeMember committeeMember){
        Set<ConstraintViolation<CommitteeMember>> violations = validator.validate(committeeMember);

        if (!violations.isEmpty()) {
            String violationsJoined = violations.stream()
                    .map(violation -> violation.getPropertyPath() + " " + violation.getMessage())
                    .collect(Collectors.joining(";"));

            ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, violationsJoined);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
        } else {
            CommitteeMember updated = committeeMemberService.update(id, committeeMember);
            return ResponseEntity.ok(updated);
        }
    }
}

package com.venomcoding.venom_coding_api.coding.approval.presentation;

import com.venomcoding.venom_coding_api.coding.approval.application.TermApprovalQueueService;
import com.venomcoding.venom_coding_api.coding.approval.application.dto.TermApprovalQueueCreateDto;
import com.venomcoding.venom_coding_api.coding.approval.application.dto.TermApprovalQueueReadDto;
import com.venomcoding.venom_coding_api.coding.approval.application.dto.TermApprovalReviewDto;
import com.venomcoding.venom_coding_api.coding.approval.domain.model.TermApprovalQueue;
import com.venomcoding.venom_coding_api.coding.approval.domain.model.TermApprovalStatus;
import com.venomcoding.venom_coding_api.coding.approval.repository.TermApprovalQueueRepository;
import com.venomcoding.venom_coding_api.infrastructure.config.SecurityUtils;
import com.venomcoding.venom_coding_api.user.domain.User;
import com.venomcoding.venom_coding_api.user.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/venom/term-approval-queue")
public class TermApprovalQueueController {
    private final TermApprovalQueueService termApprovalQueueService;
    private final UserRepository userRepository;

    public TermApprovalQueueController(TermApprovalQueueService termApprovalQueueService, UserRepository userRepository) {
        this.termApprovalQueueService = termApprovalQueueService;
        this.userRepository = userRepository;
    }


    /**
     * Submits a term change request to the approval queue.
     * <p>
     * Suggestion-style: the requestor is provided as {@code requestorUserId} (UUID publicId) in the DTO,
     * then resolved to a {@link com.venomcoding.venom_coding_api.user.domain.User} by the service.
     * </p>
     *
     * <p><b>Important</b>: This creates queue records only; it does not publish changes to live term tables.</p>
     *
     * @param dto request payload (must include requestorUserId and required fields like subsetId)
     * @return created queue item as a read DTO
     */
    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @PostMapping("/create")
    public TermApprovalQueueReadDto create(@Valid @RequestBody TermApprovalQueueCreateDto dto) {
        return termApprovalQueueService.submitForApproval(dto);
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @GetMapping("/{approvalId}")
    public TermApprovalQueueReadDto getById(@PathVariable Long approvalId) {
        return termApprovalQueueService.getById(approvalId);
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @GetMapping("/list")
    public List<TermApprovalQueueReadDto> list(@RequestParam(value = "status", required = false) String status) {
        TermApprovalStatus s = (status == null || status.isBlank())
                ? TermApprovalStatus.PENDING
                : TermApprovalStatus.valueOf(status.trim().toUpperCase());
        return termApprovalQueueService.listByStatus(s);
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @PostMapping("/{approvalId}/approve")
    public ResponseEntity<ApproveResponse> approve(
            @PathVariable Long approvalId,
            @RequestBody TermApprovalReviewDto reviewDto
    ) {
        Long termId = termApprovalQueueService.approve(approvalId, reviewDto);
        return ResponseEntity.ok(new ApproveResponse(approvalId, termId));
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @PostMapping("/{approvalId}/reject")
    public TermApprovalQueueReadDto reject(@PathVariable Long approvalId,
                                           @Valid @RequestBody TermApprovalReviewDto dto) {
        return termApprovalQueueService.reject(
                approvalId,
                dto.getReviewerUserId(),
                dto.getReviewNotes()
        );
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN +"')")
    @PostMapping("/{approvalId}/cancel")
    public TermApprovalQueueReadDto cancel(@PathVariable Long approvalId,
                                           @Valid @RequestBody TermApprovalReviewDto dto) {
        return termApprovalQueueService.cancel(
                approvalId,
                dto.getReviewerUserId(),
                dto.getReviewNotes()
        );
    }

    public static class ApproveResponse {
        private Long approvalId;
        private Long termId;

        public ApproveResponse(Long approvalId, Long termId) {
            this.approvalId = approvalId;
            this.termId = termId;
        }

        public Long getApprovalId() {
            return approvalId;
        }

        public Long getTermId() {
            return termId;
        }
    }
}

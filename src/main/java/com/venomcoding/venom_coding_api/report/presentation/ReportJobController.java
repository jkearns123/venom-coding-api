package com.venomcoding.venom_coding_api.report.presentation;

import com.venomcoding.venom_coding_api.infrastructure.config.SecurityUtils;
import com.venomcoding.venom_coding_api.report.application.ReportJobService;
import com.venomcoding.venom_coding_api.report.application.dto.CreateReportJobRequestDTO;
import com.venomcoding.venom_coding_api.report.application.dto.ReportJobReadDTO;
import com.venomcoding.venom_coding_api.report.domain.ReportJob;
import com.venomcoding.venom_coding_api.report.domain.ReportJobStatus;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/venom/reports/jobs")
public class ReportJobController {

    private final ReportJobService reportJobService;

    public ReportJobController(ReportJobService reportJobService) {
        this.reportJobService = reportJobService;
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @PostMapping("/create")
    public ReportJobReadDTO create(@RequestBody CreateReportJobRequestDTO req) {
        return reportJobService.createJob(req, currentUserEmail());
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @GetMapping("/mine")
    public List<ReportJobReadDTO> mine() {
        return reportJobService.listMine(currentUserEmail());
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @DeleteMapping("/delete/{publicId}")
    public ResponseEntity<Void> delete(@PathVariable UUID publicId) {
        String email = SecurityUtils.getCurrentUserEmail()
                .orElseThrow(() -> new IllegalArgumentException("User not authenticated"));

        reportJobService.deleteMine(publicId, email);

        return ResponseEntity.noContent().build();
    }

    private String currentUserEmail() {
        return SecurityUtils.getCurrentUserEmail().orElseThrow(() -> new IllegalArgumentException("Authenticated user email not found"));
    }

    @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @GetMapping("/{publicId}/download")
    public ResponseEntity<byte[]> download(@PathVariable UUID publicId) {

        ReportJob job = reportJobService.getForDownload(publicId, currentUserEmail());

        if (job.getStatus() != ReportJobStatus.READY || job.getFileBytes() == null) {
            return ResponseEntity.status(409).build();
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + job.getFilename() + "\"")
                .header(HttpHeaders.CONTENT_TYPE, job.getContentType())
                .body(job.getFileBytes());
    }
}

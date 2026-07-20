package com.venomcoding.venom_coding_api.coding.presentation;

import com.venomcoding.venom_coding_api.coding.application.ReleaseService;
import com.venomcoding.venom_coding_api.coding.application.dto.ReleaseCodeInfoDto;
import com.venomcoding.venom_coding_api.coding.application.dto.ReleaseSummaryDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/venom/releases")
public class ReleaseController {
    private final ReleaseService releaseService;

    public ReleaseController(ReleaseService releaseService) {
        this.releaseService = releaseService;
    }

    @GetMapping("/current-and-next")
    public ReleaseCodeInfoDto getCurrentAndNext() {
        return releaseService.getCurrentAndNext();
    }

    @GetMapping("/latest")
    public ResponseEntity<ReleaseSummaryDTO> getLatestRelease(){
        ReleaseSummaryDTO dto = releaseService.getLatestRelease();
        if (dto == null) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(dto);
    }
}

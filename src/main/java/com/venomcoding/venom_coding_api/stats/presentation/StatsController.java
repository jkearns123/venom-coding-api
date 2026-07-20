package com.venomcoding.venom_coding_api.stats.presentation;

import com.venomcoding.venom_coding_api.stats.application.StatsService;
import com.venomcoding.venom_coding_api.stats.application.dto.StatsDashboardDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final StatsService statsService;

    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    @GetMapping("/dashboard")
    public StatsDashboardDTO dashboard() {
        return statsService.dashboard();
    }
}

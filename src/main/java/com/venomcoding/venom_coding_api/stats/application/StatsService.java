package com.venomcoding.venom_coding_api.stats.application;

import com.venomcoding.venom_coding_api.stats.application.dto.DataQualityPanelDTO;
import com.venomcoding.venom_coding_api.stats.application.dto.OverviewPanelDTO;
import com.venomcoding.venom_coding_api.stats.application.dto.StatsDashboardDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StatsService {

    private final StatsQueryService statsQueryService;

    public StatsService(StatsQueryService statsQueryService) {
        this.statsQueryService = statsQueryService;
    }

    @Transactional(readOnly = true)
    public StatsDashboardDTO dashboard() {
        String latestRelease = statsQueryService.findLatestReleaseCode();

        OverviewPanelDTO overview = new OverviewPanelDTO();
        overview.setTotalUsers(statsQueryService.countTotalUsers());
        overview.setNewTermsAddedThisRelease(statsQueryService.countNewTermsAddedThisRelease(latestRelease));
        overview.setTermsPerRelease(statsQueryService.termsPerRelease());
        overview.setTaxonomyMaturityPercent(round2(statsQueryService.taxonomyMaturityPercent()));
        overview.setFastestGrowingSubset(statsQueryService.fastestGrowingSubset(latestRelease));

        DataQualityPanelDTO quality = new DataQualityPanelDTO();
        quality.setOrphanTerms(statsQueryService.countOrphanTerms());
        quality.setSpeciesWithNoBreeds(statsQueryService.countSpeciesWithNoBreeds());
        quality.setBreedsWithNoSpecies(statsQueryService.countBreedsWithNoSpecies());
        quality.setDuplicateTermNames(statsQueryService.countDuplicateTermNames());
        quality.setMissingNamingConvention(statsQueryService.countMissingNamingConvention());
        quality.setMissingReleaseCodes(statsQueryService.countMissingReleaseCodes());
        quality.setTermsNotActiveButStillReferenced(statsQueryService.countInactiveButReferencedTerms());

        StatsDashboardDTO dto = new StatsDashboardDTO();
        dto.setLatestReleaseCode(latestRelease);
        dto.setOverview(overview);
        dto.setDataQuality(quality);

        return dto;
    }

    private double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}

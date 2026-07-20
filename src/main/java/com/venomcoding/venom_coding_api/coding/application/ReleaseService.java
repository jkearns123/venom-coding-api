package com.venomcoding.venom_coding_api.coding.application;

import com.venomcoding.venom_coding_api.coding.application.dto.ReleaseCodeInfoDto;
import com.venomcoding.venom_coding_api.coding.application.dto.ReleaseSummaryDTO;
import com.venomcoding.venom_coding_api.coding.application.util.ReleaseCodeUtil;
import com.venomcoding.venom_coding_api.coding.domain.model.Release;
import com.venomcoding.venom_coding_api.coding.repository.ReleaseRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Objects;

@Service
public class ReleaseService {

    private final ReleaseRepository releaseRepository;

    public ReleaseService(ReleaseRepository releaseRepository) {
        this.releaseRepository = releaseRepository;
    }

    public String getCurrentReleaseCode() {
        return releaseRepository.findAll().stream()
                .map(Release::getCode)
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .max(Comparator.comparingLong(ReleaseCodeUtil::toNumber))
                .orElse(null); // or "a" if you prefer a default
    }

    public String getNextReleaseCode() {
        String current = getCurrentReleaseCode();
        return ReleaseCodeUtil.nextCode(current);
    }

    public Release createNextRelease() {
        String nextCode = getNextReleaseCode();
        Release release = new Release();
        release.setCode(nextCode);
        // set other fields if needed, e.g. release.setDescription(...), release.setReleaseDate(...)
        return releaseRepository.save(release);
    }

    public ReleaseCodeInfoDto getCurrentAndNext() {
        String current = getCurrentReleaseCode();
        String next = getNextReleaseCode();
        return new ReleaseCodeInfoDto(current, next);
    }

    public ReleaseSummaryDTO getLatestRelease(){
        return releaseRepository.findTopByOrderByCreatedAtDesc()
                .map(release -> new ReleaseSummaryDTO(
                        release.getCode(),
                        release.getDescription(),
                        release.getCreatedAt()
                ))
                .orElse(null);
    }
}

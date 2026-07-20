package com.venomcoding.venom_coding_api.suggestion.repository;

import com.venomcoding.venom_coding_api.suggestion.application.dto.SuggestionSummaryDTO;
import com.venomcoding.venom_coding_api.suggestion.domain.Suggestion;
import com.venomcoding.venom_coding_api.suggestion.domain.SuggestionStatus;
import com.venomcoding.venom_coding_api.user.domain.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface SuggestionRepository extends JpaRepository<Suggestion, Long> {
    List<Suggestion> findByRequestorOrderBySubmittedAtDesc(User requestor);

    List<Suggestion> findByStatusOrderBySubmittedAtDesc(SuggestionStatus status);

    Page<Suggestion> findByStatusOrderBySubmittedAtDesc(SuggestionStatus status, Pageable pageable);

    Page<Suggestion> findByRequestorPublicIdOrderBySubmittedAtDesc(UUID publicId, Pageable pageable);
}

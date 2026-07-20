package com.venomcoding.venom_coding_api.suggestion.repository;

import com.venomcoding.venom_coding_api.suggestion.domain.SuggestionDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SuggestionDocumentRepository extends JpaRepository<SuggestionDocument,Long> {
    Optional<SuggestionDocument> findByIdAndSuggestionId(Long id, Long suggestionId);
}

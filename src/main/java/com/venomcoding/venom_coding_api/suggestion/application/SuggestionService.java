package com.venomcoding.venom_coding_api.suggestion.application;

import com.venomcoding.venom_coding_api.coding.domain.model.Term;
import com.venomcoding.venom_coding_api.coding.repository.TermRepository;
import com.venomcoding.venom_coding_api.suggestion.application.dto.SuggestionAttachmentDTO;
import com.venomcoding.venom_coding_api.suggestion.application.dto.SuggestionCreateDTO;
import com.venomcoding.venom_coding_api.suggestion.application.dto.SuggestionSummaryDTO;
import com.venomcoding.venom_coding_api.suggestion.domain.Suggestion;
import com.venomcoding.venom_coding_api.suggestion.domain.SuggestionDocument;
import com.venomcoding.venom_coding_api.suggestion.domain.SuggestionStatus;
import com.venomcoding.venom_coding_api.suggestion.repository.SuggestionDocumentRepository;
import com.venomcoding.venom_coding_api.suggestion.repository.SuggestionRepository;
import com.venomcoding.venom_coding_api.user.domain.User;
import com.venomcoding.venom_coding_api.user.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SuggestionService {
    private static final long MAX_FILE_SIZE_BYTES = 10L * 1024 * 1024; // 10 MB
    private final SuggestionRepository suggestionRepository;
    private final SuggestionDocumentRepository documentRepository;
    private final UserRepository userRepository;
    private final TermRepository termRepository;

    public SuggestionService(SuggestionRepository suggestionRepository, SuggestionDocumentRepository documentRepository, UserRepository userRepository, TermRepository termRepository) {
        this.suggestionRepository = suggestionRepository;
        this.documentRepository = documentRepository;
        this.userRepository = userRepository;
        this.termRepository = termRepository;
    }

    public Suggestion createSuggestion(SuggestionCreateDTO dto, MultipartFile[] files) throws IOException {

        Suggestion suggestion = new Suggestion();
        suggestion.setRequestType(dto.getRequestType());
        suggestion.setStatus(SuggestionStatus.SUBMITTED);

        suggestion.setProposedTermName(dto.getProposedTermName());
        suggestion.setSpecies(dto.getSpecies());
        suggestion.setScope(dto.getScope());

        suggestion.setRequestorRole(dto.getRequestorRole());
        suggestion.setOrganisation(dto.getOrganisation());
        suggestion.setDetailedDescription(dto.getDetailedDescription());
        suggestion.setClinicalReferences(dto.getClinicalReferences());

        // Optional: link to existing term
        if (dto.getTermId() != null) {
            Term term = termRepository.findById(dto.getTermId())
                    .orElseThrow(() -> new IllegalArgumentException("Term not found with id " + dto.getTermId()));
            suggestion.setTerm(term);
        }

        // Optional: link to user
        if (dto.getRequestorUserId() != null) {
            User requestor = userRepository.findOneByPublicId(dto.getRequestorUserId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found with id " + dto.getRequestorUserId()));
            suggestion.setRequestor(requestor);
        }

        Suggestion saved = suggestionRepository.save(suggestion);

        // Handle optional multiple files
        if (files != null && files.length > 0) {
            for (MultipartFile file : files) {
                if (file == null || file.isEmpty()) {
                    continue;
                }

                if (file.getSize() > MAX_FILE_SIZE_BYTES) {
                    throw new IllegalArgumentException(
                            "File too large: " + file.getOriginalFilename() + ". Max size is 10MB."
                    );
                }

                SuggestionDocument document = new SuggestionDocument();
                document.setSuggestion(saved);
                document.setFileName(file.getOriginalFilename());
                document.setMimeType(
                        file.getContentType() != null ? file.getContentType() : "application/octet-stream"
                );
                document.setFileSizeBytes(file.getSize());
                document.setData(file.getBytes());

                documentRepository.save(document);
                saved.getDocuments().add(document);
            }
        }

        return saved;
    }

    public Suggestion getById(Long id) {
        return suggestionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Suggestion not found with id " + id));
    }

    @Transactional(readOnly = true)
    public List<SuggestionSummaryDTO> getByStatus(SuggestionStatus status) {
        SuggestionStatus resolved = (status == null) ? SuggestionStatus.SUBMITTED : status;


        return suggestionRepository
                .findByStatusOrderBySubmittedAtDesc(resolved)
                .stream()
                .map(this::toSummaryDTO)
                .toList();
    }

//    public Page<Suggestion> getSuggestionsByRequestor(UUID requestorPublicId, Pageable pageable) {
//        return suggestionRepository.findByRequestorPublicIdOrderBySubmittedAtDesc(requestorPublicId, pageable);
//    }

    @Transactional(readOnly = true)
    public Page<SuggestionSummaryDTO> getSuggestionsByRequestor(UUID publicId, Pageable pageable) {
        Page<Suggestion> page = suggestionRepository
                .findByRequestorPublicIdOrderBySubmittedAtDesc(publicId, pageable);

        return page.map(this::toSummaryDTO);
    }

    @Transactional
    public SuggestionSummaryDTO reject(Long suggestionId,
                                       UUID reviewerPublicId,
                                       String reviewNotes) {

        Suggestion suggestion = suggestionRepository.findById(suggestionId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Suggestion not found with id " + suggestionId));

        // Optional: enforce allowed transitions
        if (suggestion.getStatus() == SuggestionStatus.CLOSED
                || suggestion.getStatus() == SuggestionStatus.REJECTED) {
            throw new IllegalStateException("Suggestion is already " + suggestion.getStatus());
        }

        User reviewer = userRepository.findOneByPublicId(reviewerPublicId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found with id " + reviewerPublicId));

        suggestion.setStatus(SuggestionStatus.REJECTED);
        suggestion.setReviewedBy(reviewer);
        suggestion.setReviewedAt(LocalDateTime.now());
        suggestion.setReviewNotes(reviewNotes);

        return toSummaryDTO(suggestion);
    }

    @Transactional
    public SuggestionSummaryDTO close(Long suggestionId,
                                      UUID reviewerPublicId,
                                      String reviewNotes) {

        Suggestion suggestion = suggestionRepository.findById(suggestionId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Suggestion not found with id " + suggestionId));

        // Optional: choose the rules you want (e.g. only APPROVED/REJECTED can be CLOSED, etc.)
        if (suggestion.getStatus() == SuggestionStatus.CLOSED) {
            throw new IllegalStateException("Suggestion is already CLOSED");
        }

        User reviewer = userRepository.findOneByPublicId(reviewerPublicId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found with id " + reviewerPublicId));

        suggestion.setStatus(SuggestionStatus.CLOSED);
        suggestion.setReviewedBy(reviewer);
        suggestion.setReviewedAt(LocalDateTime.now());
        suggestion.setReviewNotes(reviewNotes);

        return toSummaryDTO(suggestion);
    }

    @Transactional(readOnly = true)
    private SuggestionSummaryDTO toSummaryDTO(Suggestion s) {
        Term term = s.getTerm();
        User requestor = s.getRequestor();

        List<SuggestionAttachmentDTO> attachments =
                s.getDocuments() == null
                        ? List.of()
                        : s.getDocuments().stream()
                        .map(d -> new SuggestionAttachmentDTO(
                                d.getId(),
                                s.getId(),
                                d.getFileName()
                        ))
                        .collect(Collectors.toList());

        return new SuggestionSummaryDTO(
                s.getId(),
                s.getRequestType(),
                s.getRequestType() != null ? s.getRequestType().getDisplayLabel() : null,
                s.getStatus(),
                s.getProposedTermName(),
                s.getSpecies(),
                s.getScope(),
                s.getRequestorRole(),
                s.getOrganisation(),
                s.getDetailedDescription(),
                s.getClinicalReferences(),
                s.getSubmittedAt(),
                term != null ? term.getId() : null,
                term != null ? term.getName() : null,
                requestor != null ? requestor.getPublicId() : null,
                requestor != null ? requestor.getFirstName() : null,
                attachments
        );
    }

    @Transactional
    public void deleteSuggestion(Long id) {
        Suggestion suggestion = suggestionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Suggestion not found with id " + id));

        // If your mapping uses cascade + orphanRemoval on documents, this is enough:
        suggestionRepository.delete(suggestion);
    }

    @Transactional(readOnly = true)
    public SuggestionDocument getDocument(Long suggestionId, Long documentId) {
        return documentRepository.findByIdAndSuggestionId(documentId, suggestionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Document not found for suggestionId=" + suggestionId + " and documentId=" + documentId
                ));
    }


}

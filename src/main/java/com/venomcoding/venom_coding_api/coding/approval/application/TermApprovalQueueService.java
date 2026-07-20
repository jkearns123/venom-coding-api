package com.venomcoding.venom_coding_api.coding.approval.application;

import com.venomcoding.venom_coding_api.coding.approval.application.dto.*;
import com.venomcoding.venom_coding_api.coding.approval.domain.model.*;
import com.venomcoding.venom_coding_api.coding.approval.repository.TermApprovalQueueRepository;
import com.venomcoding.venom_coding_api.coding.domain.model.*;
import com.venomcoding.venom_coding_api.coding.repository.*;
import com.venomcoding.venom_coding_api.user.domain.User;
import com.venomcoding.venom_coding_api.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TermApprovalQueueService {

    private static final String VENOM_LEGACY = "VeNom legacy";
    private final TermApprovalQueueRepository approvalQueueRepository;
    private final UserRepository userRepository;
    private final SubsetRepository subsetRepository;
    private final ScopeRepository scopeRepository;
    private final TermRepository termRepository;
    private final RelationTypeRepository relationTypeRepository;
    private final TaxonomyRepository taxonomyRepository;

    private final ReleaseRepository releaseRepository;
    private final TermTranslationRepository termTranslationRepository;
    private final TermRelationRepository termRelationRepository;
    private final TermTaxonMapRepository termTaxonMapRepository;

    public TermApprovalQueueService(TermApprovalQueueRepository approvalQueueRepository, UserRepository userRepository, SubsetRepository subsetRepository, ScopeRepository scopeRepository, TermRepository termRepository, RelationTypeRepository relationTypeRepository, TaxonomyRepository taxonomyRepository, ReleaseRepository releaseRepository, TermTranslationRepository termTranslationRepository, TermRelationRepository termRelationRepository, TermTaxonMapRepository termTaxonMapRepository) {
        this.approvalQueueRepository = approvalQueueRepository;
        this.userRepository = userRepository;
        this.subsetRepository = subsetRepository;
        this.scopeRepository = scopeRepository;
        this.termRepository = termRepository;
        this.relationTypeRepository = relationTypeRepository;
        this.taxonomyRepository = taxonomyRepository;
        this.releaseRepository = releaseRepository;
        this.termTranslationRepository = termTranslationRepository;
        this.termRelationRepository = termRelationRepository;
        this.termTaxonMapRepository = termTaxonMapRepository;
    }

    /**
     * Submits a term change request to the approval queue (Suggestion-style).
     * <p>
     * The requestor is provided as {@code requestorUserId} (UUID publicId) in the DTO and is resolved
     * via {@code userRepository.findOneByPublicId(...)}. The approval request is saved to queue tables
     * only (not published to live term tables).
     * </p>
     *
     * @param dto create DTO containing requestor publicId and the proposed changes
     * @return read DTO of the created queue item
     */
    @Transactional
    public TermApprovalQueueReadDto submitForApproval(TermApprovalQueueCreateDto dto) {
        // Resolve user (same pattern as Suggestion)
        UUID CreatedByPublicId = dto.getCreatedByUserId();
        User createdBy = userRepository.findOneByPublicId(CreatedByPublicId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id " + CreatedByPublicId));

        TermApprovalActionType actionType = parseActionType(dto.getActionType());

        validate(dto, actionType);

        Subset subset = subsetRepository.findById(dto.getSubsetId())
                .orElseThrow(() -> new IllegalArgumentException("Subset not found with id " + dto.getSubsetId()));

        TermApprovalQueue approval = new TermApprovalQueue();
        approval.setActionType(actionType);
        approval.setStatus(TermApprovalStatus.PENDING);
        approval.setCreatedBy(createdBy);
        approval.setSubset(subset);

        approval.setTermId(dto.getTermId());
        approval.setProposedName(dto.getProposedName());
        approval.setVersion(dto.getVersion());
        approval.setVersionReason(dto.getVersionReason());

        if (dto.getTaxonomy() != null) {
            TermApprovalQueueTaxonomy taxonomy = new TermApprovalQueueTaxonomy();
            taxonomy.setApproval(approval);

            TermApprovalQueueTaxonomyDto t = dto.getTaxonomy();

            // CLASS
            if (t.getClassId() != null) {
                taxonomy.setClassTaxonomy(taxonomyRepository.findById(t.getClassId())
                        .orElseThrow(() -> new IllegalArgumentException("Taxonomy not found with id " + t.getClassId())));
            } else if (hasText(t.getClassScientificName())) {
                taxonomy.setClassScientificName(t.getClassScientificName().trim());
            }

            // ORDER
            if (t.getOrderId() != null) {
                taxonomy.setOrderTaxonomy(taxonomyRepository.findById(t.getOrderId())
                        .orElseThrow(() -> new IllegalArgumentException("Taxonomy not found with id " + t.getOrderId())));
            } else if (hasText(t.getOrderScientificName())) {
                taxonomy.setOrderScientificName(t.getOrderScientificName().trim());
            }

            // FAMILY
            if (t.getFamilyId() != null) {
                taxonomy.setFamilyTaxonomy(taxonomyRepository.findById(t.getFamilyId())
                        .orElseThrow(() -> new IllegalArgumentException("Taxonomy not found with id " + t.getFamilyId())));
            } else if (hasText(t.getFamilyScientificName())) {
                taxonomy.setFamilyScientificName(t.getFamilyScientificName().trim());
            }

            // GENUS
            if (t.getGenusId() != null) {
                taxonomy.setGenusTaxonomy(taxonomyRepository.findById(t.getGenusId())
                        .orElseThrow(() -> new IllegalArgumentException("Taxonomy not found with id " + t.getGenusId())));
            } else if (hasText(t.getGenusScientificName())) {
                taxonomy.setGenusScientificName(t.getGenusScientificName().trim());
            }

            // SPECIES
            if (t.getSpeciesNodeId() != null) {
                taxonomy.setSpeciesTaxonomy(taxonomyRepository.findById(t.getSpeciesNodeId())
                        .orElseThrow(() -> new IllegalArgumentException("Taxonomy not found with id " + t.getSpeciesNodeId())));
            } else if (hasText(t.getSpeciesScientificName())) {
                taxonomy.setSpeciesScientificName(t.getSpeciesScientificName().trim());
            }

            // Only attach if something was provided
            if (taxonomyHasAnyValue(taxonomy)) {
                approval.setTaxonomy(taxonomy); // cascade saves it
            }
        }

        // scopes
        if (dto.getScopeIds() != null && !dto.getScopeIds().isEmpty()) {
            Set<Scope> scopes = dto.getScopeIds().stream()
                    .map(id -> scopeRepository.findById(id)
                            .orElseThrow(() -> new IllegalArgumentException("Scope not found with id " + id)))
                    .collect(Collectors.toSet());
            approval.setScopes(scopes);
        }

        // translations
        if (dto.getTranslations() != null) {
            dto.getTranslations().forEach(t -> {
                TermApprovalQueueTranslation entity =
                        new TermApprovalQueueTranslation(t.getLanguage(), t.getTranslationType(), t.getTranslatedTerm());
                approval.addTranslation(entity);
            });
        }

        // relationships
        if (dto.getRelationships() != null) {
            dto.getRelationships().forEach(r -> {
                RelationType relationType = relationTypeRepository.findById(r.getRelationTypeId())
                        .orElseThrow(() -> new IllegalArgumentException("RelationType not found with id " + r.getRelationTypeId()));

                Term linkedTerm = termRepository.findById(r.getLinkedTermId())
                        .orElseThrow(() -> new IllegalArgumentException("Linked term not found with id " + r.getLinkedTermId()));

                TermApprovalQueueRelation rel = new TermApprovalQueueRelation(relationType, linkedTerm);
                approval.addRelationship(rel);
            });
        }

        TermApprovalQueue saved = approvalQueueRepository.save(approval);
        return toReadDto(saved);
    }

    @Transactional(readOnly = true)
    public TermApprovalQueueReadDto getById(Long approvalId) {
        TermApprovalQueue approval = approvalQueueRepository.findById(approvalId)
                .orElseThrow(() -> new IllegalArgumentException("Approval request not found: " + approvalId));
        return toReadDto(approval);
    }

    /**
     * Lists approval requests by status (newest first).
     */
    @Transactional(readOnly = true)
    public List<TermApprovalQueueReadDto> listByStatus(TermApprovalStatus status) {
        return approvalQueueRepository.findByStatusOrderByCreatedAtDesc(status).stream()
                .map(this::toReadDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public Long approve(Long approvalId, TermApprovalReviewDto reviewDto) {

        TermApprovalQueue queue = approvalQueueRepository.findById(approvalId)
                .orElseThrow(() -> new IllegalArgumentException("Approval not found: " + approvalId));

        if (queue.getStatus() != TermApprovalStatus.PENDING) {
            throw new IllegalStateException("Approval is not PENDING (status=" + queue.getStatus() + ")");
        }

        // reviewer
        UUID reviewerPublicId = reviewDto.getReviewerUserId();
        User reviewer = userRepository.findOneByPublicId(reviewerPublicId)
                .orElseThrow(() -> new IllegalArgumentException("Reviewer not found with publicId " + reviewerPublicId));

        // release
        Release release = upsertReleaseAndReturn(queue.getVersion(), queue.getVersionReason());

        if (queue.getActionType() == TermApprovalActionType.CREATE) {
            Long newTermId = materialiseCreate(queue, release);

            queue.setStatus(TermApprovalStatus.APPROVED);
            queue.setReviewedBy(reviewer);
            queue.setReviewedAt(LocalDateTime.now());
            queue.setReviewNotes(reviewDto.getReviewNotes());
            queue.setTermId(newTermId);

            approvalQueueRepository.save(queue);
            return newTermId;
        }

        // TODO UPDATE / DELETE
        throw new UnsupportedOperationException("Unsupported actionType: " + queue.getActionType());
    }

    private Long materialiseCreate(TermApprovalQueue queue, Release release) {


        if (!hasText(queue.getProposedName())) {
            throw new IllegalArgumentException("proposedName is required for CREATE");
        }
        if (queue.getSubset() == null) {
            throw new IllegalArgumentException("subset is required for CREATE");
        }

        // TERM
        Term term = new Term();
        term.setName(queue.getProposedName().trim());
        term.setActive(true);
        term.setFirstRelease(release);

        // Join tables are automatically handled because Term owns the join mappings
        term.setScopes(queue.getScopes() == null
                ? new java.util.HashSet<>()
                : new java.util.HashSet<>(queue.getScopes()));
        Set<Subset> subsets = new java.util.HashSet<>();
        subsets.add(queue.getSubset());
        term.setSubsets(subsets);

        term = termRepository.save(term);
        Long termId = term.getId();

        // TERM_TRANSLATION
        if (queue.getTranslations() != null && !queue.getTranslations().isEmpty()) {
            for (TermApprovalQueueTranslation qt : queue.getTranslations()) {

                TermTranslation tt = new TermTranslation();
                tt.setTerm(term);
                tt.setReferenceTermName(term.getName());
                tt.setReferenceTermLabelNamingConv(VENOM_LEGACY);
                tt.setTranslatedLabel(qt.getTranslatedTerm());
                tt.setLabelType(normalizeLabelType(qt.getTranslationType()));
                tt.setCulture(qt.getLanguage());
                tt.setNamingConvention(VENOM_LEGACY);

                // IMPORTANT:
                // Your TermTranslation has @Id WITHOUT @GeneratedValue right now.
                // If the DB doesn't auto-generate it, this save will fail.
                termTranslationRepository.save(tt);
            }
        }

        // TERM_RELATION
        if (queue.getRelationships() != null && !queue.getRelationships().isEmpty()) {
            for (TermApprovalQueueRelation qr : queue.getRelationships()) {
                TermRelation rel = new TermRelation();
                rel.setFromTerm(term);
                rel.setToTerm(qr.getLinkedTerm());
                rel.setRelationType(qr.getRelationType());

                // IMPORTANT:
                // Your TermRelation has @Id WITHOUT @GeneratedValue right now.
                // If the DB doesn't auto-generate it, this save will fail.
                termRelationRepository.save(rel);
            }
        }

        // TERM_TAXON_MAP (PK = term_id)
        if (queue.getTaxonomy() != null) {
            TermApprovalQueueTaxonomy tq = queue.getTaxonomy();

            TermTaxonMap map = new TermTaxonMap();
            map.setTermId(termId);

            // Your TermTaxonMap references Taxonomy entities directly, perfect:
            map.setClassTaxonomy(tq.getClassTaxonomy());
            map.setOrderTaxonomy(tq.getOrderTaxonomy());
            map.setFamilyTaxonomy(tq.getFamilyTaxonomy());
            map.setGenusTaxonomy(tq.getGenusTaxonomy());
            map.setSpeciesTaxonomy(tq.getSpeciesTaxonomy());

            if (map.getClassTaxonomy() != null || map.getOrderTaxonomy() != null
                    || map.getFamilyTaxonomy() != null || map.getGenusTaxonomy() != null
                    || map.getSpeciesTaxonomy() != null) {
                termTaxonMapRepository.save(map);
            }
        }

        return termId;
    }

    private Release upsertReleaseAndReturn(String version, String versionReason) {
        if (version == null || version.isBlank()) {
            throw new IllegalArgumentException("version/releaseCode is required");
        }

        return releaseRepository.findById(version)
                .orElseGet(() -> {
                    Release release = new Release();
                    release.setCode(version); // your Release uses setCode(...)
                    release.setDescription(versionReason != null ? versionReason : "Release created by approval flow");
                    release.setCreatedAt(LocalDateTime.now());
                    return releaseRepository.save(release);
                });
    }

    @Transactional
    public TermApprovalQueueReadDto reject(Long approvalId,
                                           UUID reviewerPublicId,
                                           String reviewNotes) {

        TermApprovalQueue approval = approvalQueueRepository.findById(approvalId)
                .orElseThrow(() -> new IllegalArgumentException("Approval request not found: " + approvalId));

        assertCanChangeStatus(approval);

        User reviewer = userRepository.findOneByPublicId(reviewerPublicId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id " + reviewerPublicId));

        approval.setStatus(TermApprovalStatus.REJECTED);
        approval.setReviewedBy(reviewer);
        approval.setReviewedAt(LocalDateTime.now());
        approval.setReviewNotes(reviewNotes);

        TermApprovalQueue saved = approvalQueueRepository.save(approval);
        return toReadDto(saved);
    }

    @Transactional
    public TermApprovalQueueReadDto cancel(Long approvalId,
                                           UUID actorPublicId,
                                           String reviewNotes) {

        TermApprovalQueue approval = approvalQueueRepository.findById(approvalId)
                .orElseThrow(() -> new IllegalArgumentException("Approval request not found: " + approvalId));

        assertCanChangeStatus(approval);

        User actor = userRepository.findOneByPublicId(actorPublicId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id " + actorPublicId));

        approval.setStatus(TermApprovalStatus.CANCELLED);
        approval.setReviewedBy(actor);
        approval.setReviewedAt(LocalDateTime.now());
        approval.setReviewNotes(reviewNotes);

        TermApprovalQueue saved = approvalQueueRepository.save(approval);
        return toReadDto(saved);
    }

    private boolean taxonomyHasAnyValue(TermApprovalQueueTaxonomy t) {
        return t.getClassTaxonomy() != null || hasText(t.getClassScientificName())
                || t.getOrderTaxonomy() != null || hasText(t.getOrderScientificName())
                || t.getFamilyTaxonomy() != null || hasText(t.getFamilyScientificName())
                || t.getGenusTaxonomy() != null || hasText(t.getGenusScientificName())
                || t.getSpeciesTaxonomy() != null || hasText(t.getSpeciesScientificName());
    }

    private boolean hasText(String s) {
        return s != null && !s.isBlank();
    }

    private String normalizeLabelType(String raw) {
        if (raw == null) return null;
        return raw.trim().toLowerCase();
    }

    private TermApprovalQueueReadDto toReadDto(TermApprovalQueue a) {
        TermApprovalQueueReadDto dto = new TermApprovalQueueReadDto();

        dto.setApprovalId(a.getId());
        dto.setActionType(a.getActionType() != null ? a.getActionType().name() : null);
        dto.setStatus(a.getStatus() != null ? a.getStatus().name() : null);

        dto.setTermId(a.getTermId());
        dto.setSubsetId(a.getSubset() != null ? a.getSubset().getId() : null);
        dto.setSubsetName(a.getSubset() != null ? a.getSubset().getName() : null);

        dto.setProposedName(a.getProposedName());
        dto.setVersion(a.getVersion());
        dto.setVersionReason(a.getVersionReason());

        dto.setScopeIds(
                a.getScopes() == null ? Set.of()
                        : a.getScopes().stream().map(Scope::getId).collect(Collectors.toSet())
        );

        dto.setScopeNames(
                a.getScopes() == null ? Set.of()
                        : a.getScopes().stream()
                        .map(Scope::getName)
                        .collect(Collectors.toSet())
        );

        dto.setTranslations(
                a.getTranslations() == null ? Set.of()
                        : a.getTranslations().stream()
                        .map(t -> new TermApprovalQueueTranslationDto(t.getLanguage(), t.getTranslationType(), t.getTranslatedTerm()))
                        .collect(Collectors.toSet())
        );

        dto.setRelationships(
                a.getRelationships() == null ? Set.of()
                        : a.getRelationships().stream()
                        .map(r -> new TermApprovalQueueRelationDto(
                                r.getRelationType().getId(),
                                r.getLinkedTerm().getId(),
                                r.getRelationType().getName(),
                                r.getLinkedTerm().getName()
                        ))
                        .collect(Collectors.toSet())
        );

        if (a.getCreatedBy() != null) {
            dto.setCreatedByPublicId(a.getCreatedBy().getPublicId());
        }
        dto.setCreatedAt(a.getCreatedAt());

        if (a.getReviewedBy() != null) {
            dto.setReviewedByUserId(a.getReviewedBy().getId());
            dto.setReviewedByPublicId(a.getReviewedBy().getPublicId());
        }
        dto.setReviewedAt(a.getReviewedAt());
        dto.setReviewNotes(a.getReviewNotes());

        if (a.getTaxonomy() != null) {
            TermApprovalQueueTaxonomyDto t = new TermApprovalQueueTaxonomyDto();

//            if (a.getTaxonomy().getClassTaxonomy() != null) t.setClassId(a.getTaxonomy().getClassTaxonomy().getId());
//            t.setClassScientificName(a.getTaxonomy().getClassScientificName());

            if (a.getTaxonomy().getClassTaxonomy() != null) {
                t.setClassId(a.getTaxonomy().getClassTaxonomy().getId());
                t.setClassScientificName(a.getTaxonomy().getClassTaxonomy().getScientificName());
            } else {
                t.setClassScientificName(a.getTaxonomy().getClassScientificName());
            }

//            if (a.getTaxonomy().getOrderTaxonomy() != null) t.setOrderId(a.getTaxonomy().getOrderTaxonomy().getId());
//            t.setOrderScientificName(a.getTaxonomy().getOrderScientificName());

            if (a.getTaxonomy().getOrderTaxonomy() != null) {
                t.setOrderId(a.getTaxonomy().getOrderTaxonomy().getId());
                t.setOrderScientificName(a.getTaxonomy().getOrderTaxonomy().getScientificName());
            } else {
                t.setOrderScientificName(a.getTaxonomy().getOrderScientificName());
            }

//            if (a.getTaxonomy().getFamilyTaxonomy() != null) t.setFamilyId(a.getTaxonomy().getFamilyTaxonomy().getId());
//            t.setFamilyScientificName(a.getTaxonomy().getFamilyScientificName());

            if (a.getTaxonomy().getFamilyTaxonomy() != null) {
                t.setFamilyId(a.getTaxonomy().getFamilyTaxonomy().getId());
                t.setFamilyScientificName(a.getTaxonomy().getFamilyTaxonomy().getScientificName());
            } else {
                t.setFamilyScientificName(a.getTaxonomy().getFamilyScientificName());
            }

//            if (a.getTaxonomy().getGenusTaxonomy() != null) t.setGenusId(a.getTaxonomy().getGenusTaxonomy().getId());
//            t.setGenusScientificName(a.getTaxonomy().getGenusScientificName());
            if (a.getTaxonomy().getGenusTaxonomy() != null) {
                t.setGenusId(a.getTaxonomy().getGenusTaxonomy().getId());
                t.setGenusScientificName(a.getTaxonomy().getGenusTaxonomy().getScientificName());
            } else {
                t.setGenusScientificName(a.getTaxonomy().getGenusScientificName());
            }

//            if (a.getTaxonomy().getSpeciesTaxonomy() != null) t.setSpeciesNodeId(a.getTaxonomy().getSpeciesTaxonomy().getId());
//            t.setSpeciesScientificName(a.getTaxonomy().getSpeciesScientificName());
            if (a.getTaxonomy().getSpeciesTaxonomy() != null) {
                t.setSpeciesNodeId(a.getTaxonomy().getSpeciesTaxonomy().getId());
                t.setSpeciesScientificName(a.getTaxonomy().getSpeciesTaxonomy().getScientificName());
            } else {
                t.setSpeciesScientificName(a.getTaxonomy().getSpeciesScientificName());
            }

            dto.setTaxonomy(t);
        }

        return dto;
    }

    private TermApprovalActionType parseActionType(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("actionType is required");
        }
        try {
            return TermApprovalActionType.valueOf(raw.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid actionType: " + raw + " (expected CREATE/UPDATE/DELETE)");
        }
    }

    private void validate(TermApprovalQueueCreateDto dto, TermApprovalActionType actionType) {
        if (actionType == TermApprovalActionType.CREATE && dto.getTermId() != null) {
            throw new IllegalArgumentException("termId must be null for CREATE");
        }
        if ((actionType == TermApprovalActionType.UPDATE || actionType == TermApprovalActionType.DELETE) && dto.getTermId() == null) {
            throw new IllegalArgumentException("termId is required for UPDATE/DELETE");
        }

        if (actionType != TermApprovalActionType.DELETE) {
            if (dto.getProposedName() == null || dto.getProposedName().isBlank()) {
                throw new IllegalArgumentException("proposedName is required for CREATE/UPDATE");
            }
        }
    }

    private void assertCanChangeStatus(TermApprovalQueue approval) {
        TermApprovalStatus status = approval.getStatus();
        if (status == TermApprovalStatus.APPROVED
                || status == TermApprovalStatus.REJECTED
                || status == TermApprovalStatus.CANCELLED) {
            throw new IllegalStateException(
                    "Cannot change status of a request that is already " + status);
        }
    }
}

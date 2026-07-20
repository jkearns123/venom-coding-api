package com.venomcoding.venom_coding_api.report.application;

import com.venomcoding.venom_coding_api.report.application.dto.*;
import com.venomcoding.venom_coding_api.report.domain.ReportJob;
import com.venomcoding.venom_coding_api.report.domain.ReportJobStatus;
import com.venomcoding.venom_coding_api.report.repository.ReportJobRepository;
import com.venomcoding.venom_coding_api.report.util.CsvUtil;
import com.venomcoding.venom_coding_api.report.util.FileNameUtil;
import com.venomcoding.venom_coding_api.report.util.XlsxUtil;
import com.venomcoding.venom_coding_api.user.domain.User;
import com.venomcoding.venom_coding_api.user.repository.UserRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ReportJobService {
    private final ReportJobRepository reportJobRepository;
    private final TermsExportQueryService termsExportQueryService;
    private final TermsSubsetExportQueryService termsSubsetExportQueryService;
    private final TermBreedSpeciesExportQueryService termBreedSpeciesExportQueryService;
    private final TranslationsSynonymsExportQueryService translationsSynonymsExportQueryService;
    private final RelationshipExportQueryService relationshipExportQueryService;
    private final UserRepository userRepository;

    private final int MAX_JOBS_PER_USER = 5;

    public ReportJobService(ReportJobRepository reportJobRepository, TermsExportQueryService termsExportQueryService, TermsSubsetExportQueryService termsSubsetExportQueryService, TermBreedSpeciesExportQueryService termBreedSpeciesExportQueryService, TranslationsSynonymsExportQueryService translationsSynonymsExportQueryService, RelationshipExportQueryService relationshipExportQueryService, UserRepository userRepository) {
        this.reportJobRepository = reportJobRepository;
        this.termsExportQueryService = termsExportQueryService;
        this.termsSubsetExportQueryService = termsSubsetExportQueryService;
        this.termBreedSpeciesExportQueryService = termBreedSpeciesExportQueryService;
        this.translationsSynonymsExportQueryService = translationsSynonymsExportQueryService;
        this.relationshipExportQueryService = relationshipExportQueryService;
        this.userRepository = userRepository;
    }

    @Transactional
    public ReportJobReadDTO createJob(CreateReportJobRequestDTO req, String currentUserEmail) {

        if (req == null || req.getReportType() == null || req.getFormat() == null) {
            throw new IllegalArgumentException("reportType and format are required");
        }
        if (req.getReportType() != ReportType.TERMS && req.getReportType() != ReportType.TERMS_SUBSET && req.getReportType() != ReportType.TERM_BREED_SPECIES && req.getReportType() != ReportType.TRANSLATIONS_SYNONYMS && req.getReportType() != ReportType.RELATIONSHIP) {
            throw new IllegalArgumentException("Unsupported reportType: " + req.getReportType());
        }

        // IMPORTANT: adjust method name to match your repository
        User user = userRepository.findOneByEmailIgnoreCase(currentUserEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found for email: " + currentUserEmail));


        long count = reportJobRepository.countByRequestedBy_Id(user.getId());

        if (count >= MAX_JOBS_PER_USER) {
            ReportJob oldest = reportJobRepository
                    .findFirstByRequestedBy_IdOrderByRequestedAtAsc(user.getId())
                    .orElseThrow(() -> new IllegalStateException("Could not find oldest report job to delete"));

            reportJobRepository.delete(oldest);
        }

        ReportJob job = new ReportJob();
        job.setPublicId(UUID.randomUUID());
        job.setReportType(req.getReportType().name());
        job.setFormat(req.getFormat().name());
        job.setStatus(ReportJobStatus.QUEUED);
        job.setRequestedBy(user);
        job.setRequestedAt(LocalDateTime.now());

        reportJobRepository.save(job);

        // async generation
        generate(job.getId());

        return toDto(job);
    }

    @Transactional(readOnly = true)
    public List<ReportJobReadDTO> listMine(String currentUserEmail) {

        // IMPORTANT: adjust method name to match your repository
        User user = userRepository.findOneByEmailIgnoreCase(currentUserEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found for email: " + currentUserEmail));

        return reportJobRepository.findByRequestedBy_IdOrderByRequestedAtDesc(user.getId())
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional
    public void deleteMine(UUID publicId, String currentUserEmail) {

        User user = userRepository.findOneByEmailIgnoreCase(currentUserEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        ReportJob job = reportJobRepository.findByPublicId(publicId)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        if (!job.getRequestedBy().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Not allowed");
        }

        reportJobRepository.delete(job);
    }


    @Transactional(readOnly = true)
    public ReportJob getForDownload(UUID publicId, String currentUserEmail) {

        // IMPORTANT: adjust method name to match your repository
        User user = userRepository.findOneByEmailIgnoreCase(currentUserEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found for email: " + currentUserEmail));

        ReportJob job = reportJobRepository.findByPublicId(publicId)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        if (!job.getRequestedBy().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Not allowed");
        }

        return job;
    }

    @Async
    @Transactional
    public void generate(Long jobId) {

        ReportJob job = reportJobRepository.findById(jobId)
                .orElseThrow(() -> new IllegalArgumentException("Job not found"));

        try {
            job.setStatus(ReportJobStatus.GENERATING);
            reportJobRepository.save(job);

            ReportType reportType = ReportType.valueOf(job.getReportType());
            ExportFormat format = ExportFormat.valueOf(job.getFormat());

            String[] headers;
            List<String[]> rows = new ArrayList<>();
            String sheetName;
            String filename;

            switch (reportType) {
                case TERMS: {
                    sheetName = "Terms";
                    headers = new String[]{
                            "term_id", "name", "active", "first_release_code",
                            "LARGE_ANIMAL", "SMALL_ANIMAL", "FARM", "EXOTICS", "EQUINE", "AVIAN", "LAB_DIAGNOSTIC",
                            "release_description", "created_at"
                    };
                    List<TermsExportRow> data = termsExportQueryService.fetchRows();
                    for (TermsExportRow r : data) {
                        rows.add(new String[]{
                                String.valueOf(r.getTermId()),
                                r.getName(),
                                String.valueOf(r.getActive()),
                                r.getFirstReleaseCode(),

                                String.valueOf(r.getLargeAnimal()),
                                String.valueOf(r.getSmallAnimal()),
                                String.valueOf(r.getFarm()),
                                String.valueOf(r.getExotics()),
                                String.valueOf(r.getEquine()),
                                String.valueOf(r.getAvian()),
                                String.valueOf(r.getLabDiagnostic()),

                                r.getReleaseDescription(),
                                r.getReleaseCreatedAt() == null ? "" : r.getReleaseCreatedAt().toString()
                        });
                    }
                    filename = FileNameUtil.buildTermsFilename(format);
                    break;
                }
                case TERMS_SUBSET: {
                    sheetName = "Terms Subset";
                    headers = new String[]{"term_id", "term_name", "subset_id", "subset_name"};

                    List<TermsSubsetExportRow> data = termsSubsetExportQueryService.fetchRows();
                    for (TermsSubsetExportRow r : data) {
                        rows.add(new String[]{
                                String.valueOf(r.getTermId()),
                                r.getTermName(),
                                String.valueOf(r.getSubsetId()),
                                r.getSubsetName()
                        });

                    }
                    filename = FileNameUtil.buildTermsSubsetFilename(format);
                    break;
                }
                case TERM_BREED_SPECIES: {
                    sheetName = "Species Breed Map";
                    headers = new String[]{"species_id", "species_term_name", "breed_id", "breed_term_name"};

                    List<TermBreedSpeciesExportRow> data = termBreedSpeciesExportQueryService.fetchRows();
                    for (TermBreedSpeciesExportRow r : data) {
                        rows.add(new String[]{
                                String.valueOf(r.getSpeciesId()),
                                r.getSpeciesTermName(),
                                r.getBreedId() == null ? "" : String.valueOf(r.getBreedId()),
                                r.getBreedTermName()
                        });
                    }

                    filename = FileNameUtil.buildTermBreedSpeciesFilename(format);
                    break;
                }
                case TRANSLATIONS_SYNONYMS: {
                    sheetName = "Translations & Synonyms";
                    headers = new String[]{"term_id", "reference_term_name", "reference_term_label_naming_conv", "translated_label", "label_type", "culture", "term_label_naming_convention"};

                    List<TranslationsSynonymsExportRow> translationRows = translationsSynonymsExportQueryService.fetchRows();

                    for (TranslationsSynonymsExportRow r : translationRows) {
                        rows.add(new String[]{
                                String.valueOf(r.getTermId()),
                                r.getReferenceTermName(),
                                r.getReferenceTermLabelNamingConv(),
                                r.getTranslatedLabel(),
                                r.getLabelType(),
                                r.getCulture(),
                                r.getTermLabelNamingConvention()
                        });
                    }

                    filename = FileNameUtil.buildTranslationsSynonymsFilename(format);
                    break;
                }
                case RELATIONSHIP: {
                    sheetName = "Relationship";
                    headers = new String[]{"from_term_id", "from_term_name", "relationship_type", "to_term_id", "to_term_name"};

                    List<RelationshipExportRow> relationshipData = relationshipExportQueryService.fetchRows();
                    for (RelationshipExportRow r : relationshipData) {
                        rows.add(new String[]{
                                String.valueOf(r.getFromTermId()),
                                r.getFromTermName(),
                                r.getRelationshipType(),
                                String.valueOf(r.getToTermId()),
                                r.getToTermName()
                        });
                    }

                    filename = FileNameUtil.buildRelationshipFilename(format);
                    break;
                }

                default:
                    throw new IllegalArgumentException("Unsupported report type: " + reportType);
            }

            byte[] fileBytes;
            String contentType;

            if (format == ExportFormat.CSV) {
                fileBytes = CsvUtil.toPipeDelimitedBytes(headers, rows);
                contentType = "text/csv; charset=utf-8";
            } else {
                fileBytes = XlsxUtil.toXlsxBytes(sheetName, headers, rows);
                contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            }

            job.setFilename(filename);
            job.setContentType(contentType);
            job.setFileBytes(fileBytes);

            job.setStatus(ReportJobStatus.READY);
            job.setCompletedAt(LocalDateTime.now());
            job.setErrorMessage(null);

            reportJobRepository.save(job);

        } catch (Exception e) {
            job.setStatus(ReportJobStatus.FAILED);
            job.setCompletedAt(LocalDateTime.now());
            job.setErrorMessage(e.getMessage());
            reportJobRepository.save(job);
        }


    }

    private ReportJobReadDTO toDto(ReportJob job) {
        ReportJobReadDTO dto = new ReportJobReadDTO();
        dto.setPublicId(job.getPublicId());
        dto.setReportType(ReportType.valueOf(job.getReportType()));
        dto.setFormat(ExportFormat.valueOf(job.getFormat()));
        dto.setStatus(job.getStatus());
        dto.setRequestedAt(job.getRequestedAt());
        dto.setCompletedAt(job.getCompletedAt());
        dto.setFilename(job.getFilename());
        dto.setErrorMessage(job.getErrorMessage());
        return dto;
    }
}

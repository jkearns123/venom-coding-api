package com.venomcoding.venom_coding_api.report.util;

import com.venomcoding.venom_coding_api.report.application.dto.ExportFormat;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileNameUtil {

    private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    public FileNameUtil() {
    }

    public static String buildTermsFilename(ExportFormat format) {
        String ext = extension(format);
        return "terms_" + timestamp() + "." + ext;
    }

    public static String buildTermsSubsetFilename(ExportFormat format) {
        String ext = extension(format);
        return "terms_subset_" + timestamp() + "." + ext;
    }

    public static String buildTermBreedSpeciesFilename(ExportFormat format) {
        String ext = (format == ExportFormat.CSV) ? "csv" : "xlsx";
        return "term_breed_species_" + timestamp() + "." + ext;
    }

    public static String buildTranslationsSynonymsFilename(ExportFormat format) {
        String ext = extension(format);
        return "translations_synonyms_" + timestamp() + "." + ext;
    }

    public static String buildRelationshipFilename(ExportFormat format) {
        String ext = extension(format);
        return "relationship_" + timestamp() + "." + ext;
    }

    private static String extension(ExportFormat format) {
        if (format == null) {
            return "dat";
        }
        return (format == ExportFormat.CSV) ? "csv" : "xlsx";
    }

    private static String timestamp() {
        return LocalDateTime.now().format(TS);
    }
}

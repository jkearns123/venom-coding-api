package com.venomcoding.venom_coding_api.report.application;

import com.venomcoding.venom_coding_api.report.application.dto.TranslationsSynonymsExportRow;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TranslationsSynonymsExportQueryService {

    private final JdbcTemplate jdbcTemplate;

    public TranslationsSynonymsExportQueryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TranslationsSynonymsExportRow> fetchRows(){
        String sql = """
            SELECT
                tt.term_id,
                tt.reference_term_name,
                tt.reference_term_label_naming_conv,
                tt.translated_label,
                tt.label_type,
                tt.culture,
                tt.naming_convention
            FROM venom_coding.term_translation tt
            ORDER BY tt.term_id, tt.culture, tt.label_type
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            TranslationsSynonymsExportRow row = new TranslationsSynonymsExportRow();
            row.setTermId(rs.getLong("term_id"));
            row.setReferenceTermName(rs.getString("reference_term_name"));
            row.setReferenceTermLabelNamingConv(rs.getString("reference_term_label_naming_conv"));
            row.setTranslatedLabel(rs.getString("translated_label"));
            row.setLabelType(rs.getString("label_type"));
            row.setCulture(rs.getString("culture"));
            row.setTermLabelNamingConvention(rs.getString("naming_convention"));
            return row;
        });

    }
}

package com.venomcoding.venom_coding_api.report.application;

import com.venomcoding.venom_coding_api.report.application.dto.TermsSubsetExportRow;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TermsSubsetExportQueryService {

    private final JdbcTemplate jdbcTemplate;

    public TermsSubsetExportQueryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TermsSubsetExportRow> fetchRows() {

        String sql = """
            SELECT
                t.term_id,
                t.name AS term_name,
                s.subset_id,
                s.name AS subset_name
            FROM venom_coding.term_subset ts
            JOIN venom_coding.term t ON t.term_id = ts.term_id
            JOIN venom_coding.subset s ON s.subset_id = ts.subset_id
            ORDER BY t.term_id, s.subset_id
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            TermsSubsetExportRow row = new TermsSubsetExportRow();
            row.setTermId(rs.getLong("term_id"));
            row.setTermName(rs.getString("term_name"));
            row.setSubsetId(rs.getLong("subset_id"));
            row.setSubsetName(rs.getString("subset_name"));
            return row;
        });
    }
}

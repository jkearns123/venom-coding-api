package com.venomcoding.venom_coding_api.report.application;

import com.venomcoding.venom_coding_api.report.application.dto.TermsExportRow;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TermsExportQueryService {

    private final JdbcTemplate jdbcTemplate;

    public TermsExportQueryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TermsExportRow> fetchRows(){
        String sql = """
            SELECT
                t.term_id,
                t.name,
                t.active,
                t.first_release_code,

                MAX(CASE WHEN s.code = 'LARGE_ANIMAL' THEN 1 ELSE 0 END) AS large_animal,
                MAX(CASE WHEN s.code = 'SMALL_ANIMAL' THEN 1 ELSE 0 END) AS small_animal,
                MAX(CASE WHEN s.code = 'FARM' THEN 1 ELSE 0 END) AS farm,
                MAX(CASE WHEN s.code = 'EXOTICS' THEN 1 ELSE 0 END) AS exotics,
                MAX(CASE WHEN s.code = 'EQUINE' THEN 1 ELSE 0 END) AS equine,
                MAX(CASE WHEN s.code = 'AVIAN' THEN 1 ELSE 0 END) AS avian,
                MAX(CASE WHEN s.code = 'LAB_DIAGNOSTIC' THEN 1 ELSE 0 END) AS lab_diagnostic,

                r.description AS release_description,
                r.created_at AS release_created_at

            FROM venom_coding.term t
            LEFT JOIN venom_coding.term_scope ts ON ts.term_id = t.term_id
            LEFT JOIN venom_coding.scope s ON s.scope_id = ts.scope_id
            LEFT JOIN venom_coding.release r ON r.release_code = t.first_release_code

            GROUP BY t.term_id, t.name, t.active, t.first_release_code, r.description, r.created_at
            ORDER BY t.term_id
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            TermsExportRow row = new TermsExportRow();

            row.setTermId(rs.getLong("term_id")); // ok if term_id is NOT NULL
            row.setName(rs.getString("name"));

            // boolean -> DTO converts to 1/0 via setActive(boolean)
            row.setActive(rs.getBoolean("active"));

            row.setFirstReleaseCode(rs.getString("first_release_code"));

            // These are numeric flags from SQL (0/1), convert to boolean, DTO converts to 1/0
            row.setLargeAnimal(rs.getInt("large_animal") == 1);
            row.setSmallAnimal(rs.getInt("small_animal") == 1);
            row.setFarm(rs.getInt("farm") == 1);
            row.setExotics(rs.getInt("exotics") == 1);
            row.setEquine(rs.getInt("equine") == 1);
            row.setAvian(rs.getInt("avian") == 1);
            row.setLabDiagnostic(rs.getInt("lab_diagnostic") == 1);

            row.setReleaseDescription(rs.getString("release_description"));

            Timestamp ts = rs.getTimestamp("release_created_at");
            row.setReleaseCreatedAt(ts != null ? ts.toLocalDateTime() : null);

            return row;
        });
    }
}

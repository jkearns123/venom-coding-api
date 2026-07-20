package com.venomcoding.venom_coding_api.report.application;

import com.venomcoding.venom_coding_api.report.application.dto.RelationshipExportRow;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RelationshipExportQueryService {

    private final JdbcTemplate jdbcTemplate;

    public RelationshipExportQueryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<RelationshipExportRow> fetchRows() {
        String sql = """
            SELECT
                tr.from_term_id,
                t_from.name AS from_term_name,
                rt.name AS relationship_type,
                tr.to_term_id,
                t_to.name AS to_term_name
            FROM venom_coding.term_relation tr
            JOIN venom_coding.term t_from ON t_from.term_id = tr.from_term_id
            JOIN venom_coding.term t_to   ON t_to.term_id   = tr.to_term_id
            JOIN venom_coding.relation_type rt ON rt.relation_type_id = tr.relation_type_id
            ORDER BY tr.from_term_id, tr.relation_type_id, tr.to_term_id
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            RelationshipExportRow row = new RelationshipExportRow();
            row.setFromTermId(rs.getLong("from_term_id"));
            row.setFromTermName(rs.getString("from_term_name"));
            row.setRelationshipType(rs.getString("relationship_type"));
            row.setToTermId(rs.getLong("to_term_id"));
            row.setToTermName(rs.getString("to_term_name"));
            return row;
        });
    }
}

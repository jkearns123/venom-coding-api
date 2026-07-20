package com.venomcoding.venom_coding_api.report.application;

import com.venomcoding.venom_coding_api.report.application.dto.TermBreedSpeciesExportRow;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TermBreedSpeciesExportQueryService {

    private final JdbcTemplate jdbcTemplate;

    public TermBreedSpeciesExportQueryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TermBreedSpeciesExportRow> fetchRows() {

        String sql = """
            SELECT
                sbm.species_term_id AS species_id,
                st.name            AS species_term_name,
                sbm.breed_term_id  AS breed_id,
                bt.name            AS breed_term_name
            FROM venom_coding.species_breed_map sbm
            JOIN venom_coding.term st
              ON st.term_id = sbm.species_term_id
            LEFT JOIN venom_coding.term bt
              ON bt.term_id = sbm.breed_term_id
            ORDER BY sbm.species_term_id, sbm.breed_term_id
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            TermBreedSpeciesExportRow row = new TermBreedSpeciesExportRow();

            row.setSpeciesId(rs.getLong("species_id"));
            row.setSpeciesTermName(rs.getString("species_term_name"));

            // IMPORTANT: breed_id may be null -> rs.getLong gives 0, so check wasNull
            long breedId = rs.getLong("breed_id");
            if (rs.wasNull()) {
                row.setBreedId(null);
            } else {
                row.setBreedId(breedId);
            }

            row.setBreedTermName(rs.getString("breed_term_name"));
            return row;
        });
    }
}

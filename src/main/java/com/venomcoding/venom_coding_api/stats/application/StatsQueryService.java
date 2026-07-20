package com.venomcoding.venom_coding_api.stats.application;

import com.venomcoding.venom_coding_api.stats.application.dto.FastestGrowingSubsetDTO;
import com.venomcoding.venom_coding_api.stats.application.dto.TermsPerReleaseDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatsQueryService {

    private final JdbcTemplate jdbcTemplate;

    public StatsQueryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String findLatestReleaseCode() {
        // OPTION 1 (recommended): if you have a release table
        try {
            String sql = """
                SELECT r.release_code
                FROM venom_coding.release r
                ORDER BY r.created_at DESC
                LIMIT 1
            """;
            return jdbcTemplate.queryForObject(sql, String.class);
        } catch (DataAccessException ignored) {
            // OPTION 2: fallback based on terms (may be less reliable if codes aren't sortable)
            String sql = """
                SELECT t.first_release_code
                FROM venom_coding.term t
                WHERE t.first_release_code IS NOT NULL AND TRIM(t.first_release_code) <> ''
                ORDER BY t.first_release_code DESC
                LIMIT 1
            """;
            return jdbcTemplate.queryForObject(sql, String.class);
        }
    }

    public long countTotalUsers() {
        // Adjust table name if yours differs (e.g. venom_coding.app_user)
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM venom_coding.\"user\"", Long.class);
    }

    public long countNewTermsAddedThisRelease(String latestReleaseCode) {
        String sql = """
            SELECT COUNT(*)
            FROM venom_coding.term t
            WHERE t.first_release_code = ?
        """;
        return jdbcTemplate.queryForObject(sql, Long.class, latestReleaseCode);
    }

    public List<TermsPerReleaseDTO> termsPerRelease() {
        String sql = """
            SELECT t.first_release_code AS release_code, COUNT(*) AS term_count
            FROM venom_coding.term t
            WHERE t.first_release_code IS NOT NULL AND TRIM(t.first_release_code) <> ''
            GROUP BY t.first_release_code
            ORDER BY t.first_release_code
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new TermsPerReleaseDTO(
                        rs.getString("release_code"),
                        rs.getLong("term_count")
                )
        );
    }

    /**
     * Taxonomy maturity = % terms that appear in term_relation either as from_term_id OR to_term_id.
     */
    public double taxonomyMaturityPercent() {
        Long totalTerms = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM venom_coding.term", Long.class);
        if (totalTerms == null || totalTerms == 0L) return 0.0;

        String relatedSql = """
            SELECT COUNT(*) FROM venom_coding.term t
            WHERE EXISTS (SELECT 1 FROM venom_coding.term_relation tr WHERE tr.from_term_id = t.term_id)
               OR EXISTS (SELECT 1 FROM venom_coding.term_relation tr WHERE tr.to_term_id = t.term_id)
        """;
        Long relatedTerms = jdbcTemplate.queryForObject(relatedSql, Long.class);
        if (relatedTerms == null) relatedTerms = 0L;

        return (relatedTerms * 100.0) / totalTerms;
    }

    /**
     * Orphan terms = no relationships at all (neither from nor to).
     */
    public long countOrphanTerms() {
        String sql = """
            SELECT COUNT(*)
            FROM venom_coding.term t
            WHERE NOT EXISTS (SELECT 1 FROM venom_coding.term_relation tr WHERE tr.from_term_id = t.term_id)
              AND NOT EXISTS (SELECT 1 FROM venom_coding.term_relation tr WHERE tr.to_term_id = t.term_id)
        """;
        return jdbcTemplate.queryForObject(sql, Long.class);
    }

    /**
     * Species with no breeds = species_term_id exists, but no row where breed_term_id is not null for that species.
     * (Your sample has species_term_id=15458 with null breed_term_id)
     */
    public long countSpeciesWithNoBreeds() {
        String sql = """
            SELECT COUNT(*)
            FROM (
                SELECT DISTINCT sbm.species_term_id
                FROM venom_coding.species_breed_map sbm
            ) s
            WHERE NOT EXISTS (
                SELECT 1
                FROM venom_coding.species_breed_map sbm2
                WHERE sbm2.species_term_id = s.species_term_id
                  AND sbm2.breed_term_id IS NOT NULL
            )
        """;
        return jdbcTemplate.queryForObject(sql, Long.class);
    }

    /**
     * Breeds with no species (should be 0 ideally).
     * If your schema allows breed_term_id with a null species_term_id, this will catch it.
     */
    public long countBreedsWithNoSpecies() {
        String sql = """
            SELECT COUNT(*)
            FROM venom_coding.species_breed_map sbm
            WHERE sbm.breed_term_id IS NOT NULL
              AND sbm.species_term_id IS NULL
        """;
        return jdbcTemplate.queryForObject(sql, Long.class);
    }

    /**
     * Duplicate term names (case-insensitive).
     * Returns how many "extra" duplicates exist, not how many groups.
     * Example: if a name appears 3 times, it contributes 2 to this count.
     */
    public long countDuplicateTermNames() {
        String sql = """
            SELECT COALESCE(SUM(x.cnt - 1), 0) AS duplicate_count
            FROM (
                SELECT LOWER(TRIM(t.name)) AS n, COUNT(*) AS cnt
                FROM venom_coding.term t
                WHERE t.name IS NOT NULL AND TRIM(t.name) <> ''
                GROUP BY LOWER(TRIM(t.name))
                HAVING COUNT(*) > 1
            ) x
        """;
        return jdbcTemplate.queryForObject(sql, Long.class);
    }

    /**
     * Missing naming convention:
     * You mentioned "Term label naming convention" is in term_translation.
     * Adjust column name if yours differs.
     *
     * NOTE: In your earlier error you had "naming_convention" vs "term_label_naming_convention".
     * Use the real column name from the DB.
     */
    public long countMissingNamingConvention() {
        String sql = """
        SELECT COUNT(*)
        FROM venom_coding.term_translation tt
        WHERE tt.reference_term_label_naming_conv IS NULL
           OR TRIM(tt.reference_term_label_naming_conv) = ''
    """;
        return jdbcTemplate.queryForObject(sql, Long.class);
    }

    public long countMissingReleaseCodes() {
        String sql = """
            SELECT COUNT(*)
            FROM venom_coding.term t
            WHERE t.first_release_code IS NULL OR TRIM(t.first_release_code) = ''
        """;
        return jdbcTemplate.queryForObject(sql, Long.class);
    }

    /**
     * Terms not active but still referenced in relationships.
     */
    public long countInactiveButReferencedTerms() {
        String sql = """
            SELECT COUNT(*)
            FROM venom_coding.term t
            WHERE t.active = FALSE
              AND (
                EXISTS (SELECT 1 FROM venom_coding.term_relation tr WHERE tr.from_term_id = t.term_id)
                OR EXISTS (SELECT 1 FROM venom_coding.term_relation tr WHERE tr.to_term_id = t.term_id)
              )
        """;
        return jdbcTemplate.queryForObject(sql, Long.class);
    }

    /**
     * Fastest growing subset:
     * We define "growth this release" as:
     * count of terms in a subset where term.first_release_code = latestReleaseCode.
     */
    public FastestGrowingSubsetDTO fastestGrowingSubset(String latestReleaseCode) {
        String sql = """
            SELECT
                s.subset_id,
                s.name AS subset_name,
                COUNT(*) AS new_terms_this_release
            FROM venom_coding.term_subset ts
            JOIN venom_coding.subset s ON s.subset_id = ts.subset_id
            JOIN venom_coding.term t ON t.term_id = ts.term_id
            WHERE t.first_release_code = ?
            GROUP BY s.subset_id, s.name
            ORDER BY COUNT(*) DESC, s.subset_id ASC
            LIMIT 1
        """;

        List<FastestGrowingSubsetDTO> list = jdbcTemplate.query(sql, (rs, rowNum) -> {
            FastestGrowingSubsetDTO dto = new FastestGrowingSubsetDTO();
            dto.setSubsetId(rs.getLong("subset_id"));
            dto.setSubsetName(rs.getString("subset_name"));
            dto.setNewTermsThisRelease(rs.getLong("new_terms_this_release"));
            return dto;
        }, latestReleaseCode);

        // if no subset had new terms this release
        if (list.isEmpty()) {
            FastestGrowingSubsetDTO dto = new FastestGrowingSubsetDTO();
            dto.setSubsetId(null);
            dto.setSubsetName("N/A");
            dto.setNewTermsThisRelease(0);
            return dto;
        }

        return list.get(0);
    }
}

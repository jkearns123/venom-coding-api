package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.EvidenceArticle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvidenceArticleRepository extends JpaRepository<EvidenceArticle,Long> {
//    List<EvidenceArticle> findByCategoryOrderByTitleAsc(String category);
//    List<EvidenceArticle> findAllByOrderByCategoryAscTitleAsc();
    List<EvidenceArticle> findByEndDateIsNullOrderByCategoryAscTitleAsc();
    List<EvidenceArticle> findByCategoryAndEndDateIsNullOrderByTitleAsc(String category);
}

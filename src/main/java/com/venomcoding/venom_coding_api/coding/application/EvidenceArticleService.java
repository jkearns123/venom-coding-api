package com.venomcoding.venom_coding_api.coding.application;

import com.venomcoding.venom_coding_api.coding.domain.model.EvidenceArticle;
import com.venomcoding.venom_coding_api.coding.repository.EvidenceArticleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class EvidenceArticleService {

    private final EvidenceArticleRepository evidenceArticleRepository;

    public EvidenceArticleService(EvidenceArticleRepository evidenceArticleRepository) {
        this.evidenceArticleRepository = evidenceArticleRepository;
    }

    public List<EvidenceArticle> findAll() {
        return evidenceArticleRepository.findByEndDateIsNullOrderByCategoryAscTitleAsc();
    }

    public Optional<EvidenceArticle> findById(Long id) {
        return evidenceArticleRepository.findById(id);
    }

    public List<EvidenceArticle> findByCategory(String category) {
        return evidenceArticleRepository.findByCategoryAndEndDateIsNullOrderByTitleAsc(category);
    }

    @Transactional
    public EvidenceArticle create(EvidenceArticle evidenceArticle) {
        if (evidenceArticle.getStartDate() == null){
            evidenceArticle.setStartDate(LocalDate.now());
        }
        return evidenceArticleRepository.save(evidenceArticle);
    }

    @Transactional
    public EvidenceArticle update(Long id, EvidenceArticle updated) {
        return evidenceArticleRepository.findById(id)
                .map(existing -> {
                    existing.setCategory(updated.getCategory());
                    existing.setTitle(updated.getTitle());
                    existing.setCitation(updated.getCitation());
                    existing.setReferenceLink(updated.getReferenceLink());
                    return evidenceArticleRepository.save(existing);
                })
                .orElseThrow(() -> new IllegalArgumentException("Citation not found with id " + id));
    }


    @Transactional
    public void softDelete(Long id) {
        evidenceArticleRepository.findById(id)
                .ifPresentOrElse(article -> {
                    article.setEndDate(java.time.LocalDate.now().minusDays(1));
                    evidenceArticleRepository.save(article);
                }, () -> {
                    throw new IllegalArgumentException("Article not found with id " + id);
                });
    }
}

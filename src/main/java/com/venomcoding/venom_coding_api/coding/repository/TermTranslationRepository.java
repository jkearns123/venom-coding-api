package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.Term;
import com.venomcoding.venom_coding_api.coding.domain.model.TermTranslation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TermTranslationRepository extends JpaRepository<TermTranslation, Long> {
    List<TermTranslation> findByTerm(Term term);
    List<TermTranslation> findByTermAndCulture(Term term, String culture);
    List<TermTranslation> findByTermAndLabelType(Term term, String labelType);
}

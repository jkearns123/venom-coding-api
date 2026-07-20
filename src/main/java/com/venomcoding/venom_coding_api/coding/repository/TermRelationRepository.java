package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.RelationType;
import com.venomcoding.venom_coding_api.coding.domain.model.Term;
import com.venomcoding.venom_coding_api.coding.domain.model.TermRelation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TermRelationRepository extends JpaRepository<TermRelation, Long> {
    List<TermRelation> findByFromTerm(Term fromTerm);
    List<TermRelation> findByToTerm(Term toTerm);
    List<TermRelation> findByFromTermAndRelationType(Term fromTerm, RelationType relationType);
    List<TermRelation> findByToTermAndRelationType(Term toTerm, RelationType relationType);
}

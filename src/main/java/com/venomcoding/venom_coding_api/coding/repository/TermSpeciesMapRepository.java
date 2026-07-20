//package com.venomcoding.venom_coding_api.coding.repository;
//
//import com.venomcoding.venom_coding_api.coding.domain.model.TermSpeciesMap;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public interface TermSpeciesMapRepository extends JpaRepository<TermSpeciesMap,Long> {
//    Optional<TermSpeciesMap> findByTermId(Long termId);
//    List<TermSpeciesMap> findBySpecies_Id(Long speciesId);
//}

package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.SpeciesBreedMap;
import com.venomcoding.venom_coding_api.coding.domain.model.Term;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SpeciesBreedMapRepository extends JpaRepository<SpeciesBreedMap,Long> {

//    List<SpeciesBreedMap> findBySpeciesTerm(Term speciesTerm);
//
//    List<SpeciesBreedMap> findByBreedTerm(Term breedTerm);
    List<SpeciesBreedMap> findBySpeciesTermId(Long speciesTermId);
    List<SpeciesBreedMap> findByBreedTermId(Long breedTermId);
    Optional<SpeciesBreedMap> findFirstByBreedTermId(Long breedTermId);
}

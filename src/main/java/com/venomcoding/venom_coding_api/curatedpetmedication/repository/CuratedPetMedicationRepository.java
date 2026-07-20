package com.venomcoding.venom_coding_api.curatedpetmedication.repository;

import com.venomcoding.venom_coding_api.curatedpetmedication.domain.CuratedPetMedication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuratedPetMedicationRepository extends JpaRepository<CuratedPetMedication, Long> {

}

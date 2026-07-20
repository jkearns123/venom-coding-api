package com.venomcoding.venom_coding_api.curatedpetmedication.mapper;

import com.venomcoding.venom_coding_api.curatedpetmedication.application.dto.CuratedPetMedicationCreateUpdateDTO;
import com.venomcoding.venom_coding_api.curatedpetmedication.application.dto.CuratedPetMedicationReadDTO;
import com.venomcoding.venom_coding_api.curatedpetmedication.domain.CuratedPetMedication;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CuratedPetMedicationMapper {

    CuratedPetMedication toEntity(CuratedPetMedicationCreateUpdateDTO dto);

    CuratedPetMedicationReadDTO toReadDto(CuratedPetMedication entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(CuratedPetMedicationCreateUpdateDTO dto, @MappingTarget CuratedPetMedication entity);
}

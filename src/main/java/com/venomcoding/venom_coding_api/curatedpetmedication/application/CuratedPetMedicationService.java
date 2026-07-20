package com.venomcoding.venom_coding_api.curatedpetmedication.application;

import com.venomcoding.venom_coding_api.curatedpetmedication.application.dto.CuratedPetMedicationCreateUpdateDTO;
import com.venomcoding.venom_coding_api.curatedpetmedication.application.dto.CuratedPetMedicationReadDTO;
import com.venomcoding.venom_coding_api.curatedpetmedication.domain.CuratedPetMedication;
import com.venomcoding.venom_coding_api.curatedpetmedication.mapper.CuratedPetMedicationMapper;
import com.venomcoding.venom_coding_api.curatedpetmedication.repository.CuratedPetMedicationRepository;
import com.venomcoding.venom_coding_api.user.application.Auth0Service;
import com.venomcoding.venom_coding_api.user.application.UserService;
import com.venomcoding.venom_coding_api.user.application.dto.ReadUserDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CuratedPetMedicationService {
    private final CuratedPetMedicationRepository curatedPetMedicationRepository;
    private final CuratedPetMedicationMapper curatedPetMedicationMapper;
    private final UserService userService;
    private final Auth0Service auth0Service;

    public CuratedPetMedicationService(CuratedPetMedicationRepository curatedPetMedicationRepository, CuratedPetMedicationMapper curatedPetMedicationMapper, UserService userService, Auth0Service auth0Service) {
        this.curatedPetMedicationRepository = curatedPetMedicationRepository;
        this.curatedPetMedicationMapper = curatedPetMedicationMapper;
        this.userService = userService;
        this.auth0Service = auth0Service;
    }

    public Page<CuratedPetMedicationReadDTO> list(Pageable pageable) {
        return curatedPetMedicationRepository.findAll(pageable).map(curatedPetMedicationMapper::toReadDto);
    }

    public CuratedPetMedicationReadDTO get(Long id) {
        CuratedPetMedication curatedPetMedication = curatedPetMedicationRepository.findById(id)
                .orElseThrow(() -> new CuratedPetMedicationException("Medication not found: " + id));
        ReadUserDTO userConnected = userService.getAuthenticatedUserFromSecurityContext();

        return curatedPetMedicationMapper.toReadDto(curatedPetMedication);
    }


    @Transactional
    public CuratedPetMedication create(CuratedPetMedication curatedPetMedication) {
        ReadUserDTO userConnected = userService.getAuthenticatedUserFromSecurityContext();
        CuratedPetMedication saved = curatedPetMedicationRepository.saveAndFlush(curatedPetMedication);
        auth0Service.addAdminRoleToUser(userConnected);
        return saved;
    }

    public CuratedPetMedicationReadDTO update(Long id, CuratedPetMedicationCreateUpdateDTO dto) {
        CuratedPetMedication entity = curatedPetMedicationRepository.findById(id)
                .orElseThrow(() -> new CuratedPetMedicationException("Medication not found: " + id));
        // full update (replace nulls with nulls) — or use IGNORE via the mapper if you prefer PATCH-like behaviour
        curatedPetMedicationMapper.updateEntityFromDto(dto, entity);
        entity = curatedPetMedicationRepository.save(entity);
        return curatedPetMedicationMapper.toReadDto(entity);
    }

    public void delete(Long id) {
        if (!curatedPetMedicationRepository.existsById(id)) {
            throw new CuratedPetMedicationException("Medication not found: " + id);
        }
        curatedPetMedicationRepository.deleteById(id);
    }
}

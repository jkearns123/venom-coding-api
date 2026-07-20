package com.venomcoding.venom_coding_api.curatedpetmedication.presentation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.venomcoding.venom_coding_api.curatedpetmedication.application.CuratedPetMedicationService;
import com.venomcoding.venom_coding_api.curatedpetmedication.application.dto.CuratedPetMedicationCreateUpdateDTO;
import com.venomcoding.venom_coding_api.curatedpetmedication.application.dto.CuratedPetMedicationReadDTO;
import com.venomcoding.venom_coding_api.curatedpetmedication.domain.CuratedPetMedication;
import com.venomcoding.venom_coding_api.user.application.UserService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Valid;
import jakarta.validation.Validator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/curated-medications")
public class CuratedPetMedicationController {
    private final CuratedPetMedicationService curatedPetMedicationService;
    private final Validator validator;
    private final UserService userService;
    private ObjectMapper objectMapper = new ObjectMapper();

    public CuratedPetMedicationController(CuratedPetMedicationService curatedPetMedicationService, Validator validator, UserService userService) {
        this.curatedPetMedicationService = curatedPetMedicationService;
        this.validator = validator;
        this.userService = userService;
    }

    @GetMapping
    public Page<CuratedPetMedicationReadDTO> list(Pageable pageable) {
        return curatedPetMedicationService.list(pageable);
    }

    @GetMapping("/{id}")
    public CuratedPetMedicationReadDTO get(@PathVariable Long id) {
        return curatedPetMedicationService.get(id);
    }

    @PostMapping(value = "/create")
    public ResponseEntity<?> create(@RequestBody CuratedPetMedication curatedPetMedication) throws IOException {
        Set<ConstraintViolation<CuratedPetMedication>> violations = validator.validate(curatedPetMedication);
        if (!violations.isEmpty()) {
            String violationsJoined = violations.stream()
                    .map(violation -> violation.getPropertyPath() + " " + violation.getMessage())
                    .collect(Collectors.joining(";"));

            ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, violationsJoined);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
        } else {
            CuratedPetMedication saved = curatedPetMedicationService.create(curatedPetMedication);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        }
    }

    @PutMapping("/{id}")
    public CuratedPetMedicationReadDTO update(@PathVariable Long id,
                                              @Valid @RequestBody CuratedPetMedicationCreateUpdateDTO dto) {
        return curatedPetMedicationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        curatedPetMedicationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

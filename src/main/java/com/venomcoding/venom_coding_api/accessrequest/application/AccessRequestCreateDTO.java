package com.venomcoding.venom_coding_api.accessrequest.application;

import java.time.LocalDate;

public record AccessRequestCreateDTO(String fullName,
                                     String email,
                                     String organisation,
                                     String intendedUse,
                                     String accessType,
                                     String reason,
                                     LocalDate accessStartDate,
                                     LocalDate accessEndDate,
                                     boolean confirmed) {
}

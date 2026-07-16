package com.doxabeta.dto;

import com.doxabeta.entity.StudentStatus;
import jakarta.validation.constraints.Email;

public record StudentUpdateRequest(
        String code,
        String name,
        @Email String email,
        StudentStatus status,
        Long cohortId,
        Long mentorId
) {
}

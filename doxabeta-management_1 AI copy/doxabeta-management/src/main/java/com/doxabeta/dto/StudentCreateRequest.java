package com.doxabeta.dto;

import com.doxabeta.entity.StudentStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record StudentCreateRequest(
        @NotBlank String code,
        @NotBlank String name,
        @Email String email,
        StudentStatus status,
        Long cohortId,
        Long mentorId
) {
}

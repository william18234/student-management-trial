package com.doxabeta.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AssignmentCreateRequest(
        @NotNull Long studentId,
        @NotBlank String title,
        String description
) {
}

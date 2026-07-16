package com.doxabeta.dto;

import jakarta.validation.constraints.NotBlank;

public record CohortCreateRequest(
        @NotBlank String name
) {
}

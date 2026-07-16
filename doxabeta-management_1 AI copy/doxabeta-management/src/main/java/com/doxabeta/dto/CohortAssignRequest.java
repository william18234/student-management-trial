package com.doxabeta.dto;

import jakarta.validation.constraints.NotBlank;

public record CohortAssignRequest(
        @NotBlank String cohort
) {
}

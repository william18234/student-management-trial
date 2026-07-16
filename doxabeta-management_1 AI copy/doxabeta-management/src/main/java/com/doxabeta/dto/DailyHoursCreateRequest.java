package com.doxabeta.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record DailyHoursCreateRequest(
        @NotNull Long studentId,
        @NotNull LocalDate date,
        @NotNull LocalTime timeIn,
        @NotNull LocalTime timeOut,
        String notes
) {
}

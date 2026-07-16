package com.doxabeta.dto;

public record SeedResult(
        int rowsProcessed,
        int cohortsCreated,
        int mentorsCreated,
        int mentorsUpdated,
        int studentsCreated,
        int studentsUpdated
) {
}

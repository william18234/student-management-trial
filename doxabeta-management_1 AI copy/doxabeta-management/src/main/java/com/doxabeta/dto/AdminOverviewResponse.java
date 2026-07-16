package com.doxabeta.dto;

public record AdminOverviewResponse(
        String status,
        long studentCount,
        long mentorCount,
        long cohortCount,
        long dailyHoursCount,
        long reviewCount,
        long assignmentCount
) {
}

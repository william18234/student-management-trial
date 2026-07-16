package com.doxabeta.dto;

import com.doxabeta.entity.Cohort;

public record CohortResponse(
        Long id,
        String name,
        long studentCount
) {
    public static CohortResponse from(Cohort c, long studentCount) {
        return new CohortResponse(c.getId(), c.getName(), studentCount);
    }
}

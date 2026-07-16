package com.doxabeta.dto;

import java.util.List;

public record AdminRawJsonResponse(
        List<StudentResponse> students,
        List<MentorResponse> mentors,
        List<CohortResponse> cohorts,
        List<DailyHoursResponse> dailyHours,
        List<ReviewResponse> reviews,
        List<AssignmentResponse> assignments
) {
}

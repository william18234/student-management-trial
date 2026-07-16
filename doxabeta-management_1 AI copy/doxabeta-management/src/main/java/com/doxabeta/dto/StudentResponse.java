package com.doxabeta.dto;

import com.doxabeta.entity.Student;
import com.doxabeta.entity.StudentStatus;

public record StudentResponse(
        Long id,
        String code,
        String name,
        String email,
        StudentStatus status,
        Long cohortId,
        String cohortName,
        Long mentorId,
        String mentorName
) {
    public static StudentResponse from(Student s) {
        return new StudentResponse(
                s.getId(),
                s.getCode(),
                s.getName(),
                s.getEmail(),
                s.getStatus(),
                s.getCohort() != null ? s.getCohort().getId() : null,
                s.getCohort() != null ? s.getCohort().getName() : null,
                s.getMentor() != null ? s.getMentor().getId() : null,
                s.getMentor() != null ? s.getMentor().getName() : null
        );
    }
}

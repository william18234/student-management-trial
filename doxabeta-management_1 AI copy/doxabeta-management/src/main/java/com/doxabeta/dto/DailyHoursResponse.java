package com.doxabeta.dto;

import com.doxabeta.entity.DailyHours;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public record DailyHoursResponse(
        Long id,
        Long studentId,
        String studentName,
        LocalDate date,
        LocalTime timeIn,
        LocalTime timeOut,
        double hoursWorked,
        String notes
) {
    public static DailyHoursResponse from(DailyHours d) {
        double hours = 0.0;
        if (d.getTimeIn() != null && d.getTimeOut() != null) {
            hours = Duration.between(d.getTimeIn(), d.getTimeOut()).toMinutes() / 60.0;
        }
        return new DailyHoursResponse(
                d.getId(),
                d.getStudent() != null ? d.getStudent().getId() : null,
                d.getStudent() != null ? d.getStudent().getName() : null,
                d.getDate(),
                d.getTimeIn(),
                d.getTimeOut(),
                Math.round(hours * 100.0) / 100.0,
                d.getNotes()
        );
    }
}

package com.doxabeta.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "daily_hours")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DailyHours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    @JsonIgnoreProperties({"mentor", "cohort"})
    private Student student;

    @NotNull
    private LocalDate date;

    @NotNull
    private LocalTime timeIn;

    @NotNull
    private LocalTime timeOut;

    @Column(length = 1000)
    private String notes;
}

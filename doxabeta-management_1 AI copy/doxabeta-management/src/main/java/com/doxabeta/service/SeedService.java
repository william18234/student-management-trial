package com.doxabeta.service;

import com.doxabeta.dto.SeedResult;
import com.doxabeta.entity.Cohort;
import com.doxabeta.entity.Mentor;
import com.doxabeta.entity.Student;
import com.doxabeta.entity.StudentStatus;
import com.doxabeta.repository.CohortRepository;
import com.doxabeta.repository.MentorRepository;
import com.doxabeta.repository.StudentRepository;
import com.opencsv.CSVReaderHeaderAware;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Optional;

/**
 * Seeds the database from src/main/resources/students.csv on startup.
 * Idempotent: matches existing records by student code, mentor code, and cohort name,
 * so re-running the seed (e.g. via POST /api/admin/seed) never creates duplicates.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class SeedService implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final MentorRepository mentorRepository;
    private final CohortRepository cohortRepository;
    private final ResourceLoader resourceLoader;

    @Override
    public void run(String... args) throws Exception {
        SeedResult result = seedFromClasspath();
        log.info("Startup seed complete: {} rows processed, {} cohorts created, {} mentors created/{} updated, {} students created/{} updated",
                result.rowsProcessed(), result.cohortsCreated(), result.mentorsCreated(), result.mentorsUpdated(),
                result.studentsCreated(), result.studentsUpdated());
    }

    @Transactional
    public SeedResult seedFromClasspath() throws Exception {
        Resource resource = resourceLoader.getResource("classpath:students.csv");
        int rows = 0;
        int cohortsCreated = 0;
        int mentorsCreated = 0;
        int mentorsUpdated = 0;
        int studentsCreated = 0;
        int studentsUpdated = 0;

        try (Reader reader = new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8);
             CSVReaderHeaderAware csvReader = new CSVReaderHeaderAware(reader)) {

            Map<String, String> row;
            while ((row = csvReader.readMap()) != null) {
                rows++;

                String cohortName = trimToNull(row.get("cohortName"));
                String mentorCode = trimToNull(row.get("mentorCode"));
                String mentorName = trimToNull(row.get("mentorName"));
                String mentorEmail = trimToNull(row.get("mentorEmail"));
                String studentCode = trimToNull(row.get("studentCode"));
                String studentName = trimToNull(row.get("studentName"));
                String studentEmail = trimToNull(row.get("studentEmail"));
                String statusRaw = trimToNull(row.get("status"));

                Cohort cohort = null;
                if (cohortName != null) {
                    Optional<Cohort> existingCohort = cohortRepository.findByName(cohortName);
                    if (existingCohort.isPresent()) {
                        cohort = existingCohort.get();
                    } else {
                        Cohort newCohort = new Cohort();
                        newCohort.setName(cohortName);
                        cohort = cohortRepository.save(newCohort);
                        cohortsCreated++;
                    }
                }

                Mentor mentor = null;
                if (mentorCode != null) {
                    Optional<Mentor> existingMentor = mentorRepository.findByCode(mentorCode);
                    if (existingMentor.isPresent()) {
                        mentor = existingMentor.get();
                        mentor.setName(mentorName);
                        mentor.setEmail(mentorEmail);
                        mentorsUpdated++;
                    } else {
                        mentor = new Mentor();
                        mentor.setCode(mentorCode);
                        mentor.setName(mentorName);
                        mentor.setEmail(mentorEmail);
                        mentorsCreated++;
                    }
                    mentor = mentorRepository.save(mentor);
                }

                if (studentCode != null) {
                    Optional<Student> existingStudent = studentRepository.findByCode(studentCode);
                    Student student = existingStudent.orElseGet(Student::new);
                    boolean isNew = existingStudent.isEmpty();
                    student.setCode(studentCode);
                    student.setName(studentName);
                    student.setEmail(studentEmail);
                    student.setStatus(parseStatus(statusRaw));
                    student.setCohort(cohort);
                    student.setMentor(mentor);
                    studentRepository.save(student);
                    if (isNew) {
                        studentsCreated++;
                    } else {
                        studentsUpdated++;
                    }
                }
            }
        }

        return new SeedResult(rows, cohortsCreated, mentorsCreated, mentorsUpdated, studentsCreated, studentsUpdated);
    }

    private StudentStatus parseStatus(String raw) {
        if (raw == null) {
            return StudentStatus.ACTIVE;
        }
        try {
            return StudentStatus.valueOf(raw.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return StudentStatus.ACTIVE;
        }
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}

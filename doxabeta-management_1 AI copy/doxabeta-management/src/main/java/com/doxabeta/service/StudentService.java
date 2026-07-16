package com.doxabeta.service;

import com.doxabeta.dto.StudentCreateRequest;
import com.doxabeta.dto.StudentResponse;
import com.doxabeta.dto.StudentUpdateRequest;
import com.doxabeta.entity.Cohort;
import com.doxabeta.entity.Mentor;
import com.doxabeta.entity.Student;
import com.doxabeta.entity.StudentStatus;
import com.doxabeta.exception.DuplicateResourceException;
import com.doxabeta.exception.ResourceNotFoundException;
import com.doxabeta.repository.CohortRepository;
import com.doxabeta.repository.MentorRepository;
import com.doxabeta.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final MentorRepository mentorRepository;
    private final CohortRepository cohortRepository;

    @Transactional(readOnly = true)
    public List<StudentResponse> search(Long mentorId, String cohort, StudentStatus status) {
        return studentRepository.search(mentorId, cohort, status).stream()
                .map(StudentResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse getById(Long id) {
        return StudentResponse.from(findStudentOrThrow(id));
    }

    @Transactional
    public StudentResponse create(StudentCreateRequest request) {
        if (studentRepository.existsByCode(request.code())) {
            throw new DuplicateResourceException("A student with code '" + request.code() + "' already exists");
        }
        Student student = new Student();
        student.setCode(request.code());
        student.setName(request.name());
        student.setEmail(request.email());
        student.setStatus(request.status() != null ? request.status() : StudentStatus.ACTIVE);
        if (request.cohortId() != null) {
            student.setCohort(findCohortOrThrow(request.cohortId()));
        }
        if (request.mentorId() != null) {
            student.setMentor(findMentorOrThrow(request.mentorId()));
        }
        return StudentResponse.from(studentRepository.save(student));
    }

    @Transactional
    public StudentResponse update(Long id, StudentUpdateRequest request) {
        Student student = findStudentOrThrow(id);
        if (request.code() != null && !request.code().isBlank()) {
            student.setCode(request.code());
        }
        if (request.name() != null && !request.name().isBlank()) {
            student.setName(request.name());
        }
        if (request.email() != null && !request.email().isBlank()) {
            student.setEmail(request.email());
        }
        if (request.status() != null) {
            student.setStatus(request.status());
        }
        if (request.cohortId() != null) {
            student.setCohort(findCohortOrThrow(request.cohortId()));
        }
        if (request.mentorId() != null) {
            student.setMentor(findMentorOrThrow(request.mentorId()));
        }
        return StudentResponse.from(studentRepository.save(student));
    }

    @Transactional
    public StudentResponse assignMentor(Long studentId, Long mentorId) {
        Student student = findStudentOrThrow(studentId);
        student.setMentor(findMentorOrThrow(mentorId));
        return StudentResponse.from(studentRepository.save(student));
    }

    @Transactional
    public StudentResponse assignCohort(Long studentId, String cohortName) {
        Student student = findStudentOrThrow(studentId);
        Cohort cohort = cohortRepository.findByName(cohortName)
                .orElseGet(() -> cohortRepository.save(newCohort(cohortName)));
        student.setCohort(cohort);
        return StudentResponse.from(studentRepository.save(student));
    }

    private Cohort newCohort(String name) {
        Cohort cohort = new Cohort();
        cohort.setName(name);
        return cohort;
    }

    private Student findStudentOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Student", id));
    }

    private Mentor findMentorOrThrow(Long id) {
        return mentorRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Mentor", id));
    }

    private Cohort findCohortOrThrow(Long id) {
        return cohortRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Cohort", id));
    }
}

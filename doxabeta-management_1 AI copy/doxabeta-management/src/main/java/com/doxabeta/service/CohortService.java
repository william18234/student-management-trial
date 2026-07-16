package com.doxabeta.service;

import com.doxabeta.dto.CohortCreateRequest;
import com.doxabeta.dto.CohortResponse;
import com.doxabeta.dto.StudentResponse;
import com.doxabeta.entity.Cohort;
import com.doxabeta.exception.DuplicateResourceException;
import com.doxabeta.exception.ResourceNotFoundException;
import com.doxabeta.repository.CohortRepository;
import com.doxabeta.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CohortService {

    private final CohortRepository cohortRepository;
    private final StudentRepository studentRepository;

    @Transactional(readOnly = true)
    public List<CohortResponse> findAll() {
        return cohortRepository.findAll().stream()
                .map(c -> CohortResponse.from(c, studentRepository.findByCohortIdOrderById(c.getId()).size()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getStudents(Long cohortId) {
        findCohortOrThrow(cohortId);
        return studentRepository.findByCohortIdOrderById(cohortId).stream()
                .map(StudentResponse::from)
                .toList();
    }

    @Transactional
    public CohortResponse create(CohortCreateRequest request) {
        if (cohortRepository.existsByName(request.name())) {
            throw new DuplicateResourceException("A cohort named '" + request.name() + "' already exists");
        }
        Cohort cohort = new Cohort();
        cohort.setName(request.name());
        Cohort saved = cohortRepository.save(cohort);
        return CohortResponse.from(saved, 0);
    }

    private Cohort findCohortOrThrow(Long id) {
        return cohortRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Cohort", id));
    }
}

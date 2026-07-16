package com.doxabeta.controller;

import com.doxabeta.dto.CohortAssignRequest;
import com.doxabeta.dto.StudentCreateRequest;
import com.doxabeta.dto.StudentResponse;
import com.doxabeta.dto.StudentUpdateRequest;
import com.doxabeta.entity.StudentStatus;
import com.doxabeta.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public List<StudentResponse> list(
            @RequestParam(required = false) Long mentorId,
            @RequestParam(required = false) String cohort,
            @RequestParam(required = false) StudentStatus status
    ) {
        return studentService.search(mentorId, cohort, status);
    }

    @GetMapping("/{id}")
    public StudentResponse getById(@PathVariable Long id) {
        return studentService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse create(@Valid @RequestBody StudentCreateRequest request) {
        return studentService.create(request);
    }

    @PutMapping("/{id}")
    public StudentResponse update(@PathVariable Long id, @Valid @RequestBody StudentUpdateRequest request) {
        return studentService.update(id, request);
    }

    @PutMapping("/{id}/mentor/{mentorId}")
    public StudentResponse assignMentor(@PathVariable Long id, @PathVariable Long mentorId) {
        return studentService.assignMentor(id, mentorId);
    }

    @PutMapping("/{id}/cohort")
    public StudentResponse assignCohort(@PathVariable Long id, @Valid @RequestBody CohortAssignRequest request) {
        return studentService.assignCohort(id, request.cohort());
    }
}

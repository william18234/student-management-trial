package com.doxabeta.controller;

import com.doxabeta.dto.CohortCreateRequest;
import com.doxabeta.dto.CohortResponse;
import com.doxabeta.dto.StudentResponse;
import com.doxabeta.service.CohortService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cohorts")
@RequiredArgsConstructor
public class CohortController {

    private final CohortService cohortService;

    @GetMapping
    public List<CohortResponse> list() {
        return cohortService.findAll();
    }

    @GetMapping("/{id}/students")
    public List<StudentResponse> getStudents(@PathVariable Long id) {
        return cohortService.getStudents(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CohortResponse create(@Valid @RequestBody CohortCreateRequest request) {
        return cohortService.create(request);
    }
}

package com.doxabeta.controller;

import com.doxabeta.dto.AssignmentCreateRequest;
import com.doxabeta.dto.AssignmentGradeRequest;
import com.doxabeta.dto.AssignmentResponse;
import com.doxabeta.service.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping
    public List<AssignmentResponse> list(@RequestParam(required = false) Long studentId) {
        return assignmentService.findByStudent(studentId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AssignmentResponse create(@Valid @RequestBody AssignmentCreateRequest request) {
        return assignmentService.create(request);
    }

    @PutMapping("/{id}/grade")
    public AssignmentResponse grade(@PathVariable Long id, @Valid @RequestBody AssignmentGradeRequest request) {
        return assignmentService.grade(id, request);
    }
}

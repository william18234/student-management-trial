package com.doxabeta.controller;

import com.doxabeta.dto.MentorCreateRequest;
import com.doxabeta.dto.MentorResponse;
import com.doxabeta.dto.StudentResponse;
import com.doxabeta.service.MentorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mentors")
@RequiredArgsConstructor
public class MentorController {

    private final MentorService mentorService;

    @GetMapping
    public List<MentorResponse> list() {
        return mentorService.findAll();
    }

    @GetMapping("/{id}")
    public MentorResponse getById(@PathVariable Long id) {
        return mentorService.getById(id);
    }

    @GetMapping("/{id}/students")
    public List<StudentResponse> getStudents(@PathVariable Long id) {
        return mentorService.getStudents(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MentorResponse create(@Valid @RequestBody MentorCreateRequest request) {
        return mentorService.create(request);
    }
}

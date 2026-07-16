package com.doxabeta.controller;

import com.doxabeta.dto.DailyHoursCreateRequest;
import com.doxabeta.dto.DailyHoursResponse;
import com.doxabeta.service.DailyHoursService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/daily-hours")
@RequiredArgsConstructor
public class DailyHoursController {

    private final DailyHoursService dailyHoursService;

    @GetMapping
    public List<DailyHoursResponse> list(@RequestParam(required = false) Long studentId) {
        return dailyHoursService.findByStudent(studentId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DailyHoursResponse create(@Valid @RequestBody DailyHoursCreateRequest request) {
        return dailyHoursService.create(request);
    }
}

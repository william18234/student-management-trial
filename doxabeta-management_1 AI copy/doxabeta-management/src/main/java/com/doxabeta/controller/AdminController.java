package com.doxabeta.controller;

import com.doxabeta.dto.AdminOverviewResponse;
import com.doxabeta.dto.AdminRawJsonResponse;
import com.doxabeta.dto.SeedResult;
import com.doxabeta.service.AdminService;
import com.doxabeta.service.SeedService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;
    private final SeedService seedService;

    @GetMapping("/overview")
    public AdminOverviewResponse overview() {
        return adminService.overview();
    }

    @GetMapping("/raw-json")
    public AdminRawJsonResponse rawJson() {
        return adminService.rawJson();
    }

    @PostMapping("/seed")
    public SeedResult seed() throws Exception {
        return seedService.seedFromClasspath();
    }
}

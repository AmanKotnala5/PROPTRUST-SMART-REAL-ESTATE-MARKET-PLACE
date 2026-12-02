package com.proptrust.controller;

import com.proptrust.dto.AdminDashboardStatsDto;
import com.proptrust.dto.DuplicateFlagDto;
import com.proptrust.dto.PropertyResponseDto;
import com.proptrust.dto.UserSummaryDto;
import com.proptrust.entity.DuplicateStatus;
import com.proptrust.service.AdminDashboardService;
import com.proptrust.service.DuplicateDetectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminDashboardService adminDashboardService;
    private final DuplicateDetectionService duplicateDetectionService;

    public AdminController(AdminDashboardService adminDashboardService,
                           DuplicateDetectionService duplicateDetectionService) {
        this.adminDashboardService = adminDashboardService;
        this.duplicateDetectionService = duplicateDetectionService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardStatsDto> getDashboardStats() {
        return ResponseEntity.ok(adminDashboardService.getDashboardStatistics());
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserSummaryDto>> getAllUsers() {
        return ResponseEntity.ok(adminDashboardService.getAllUsers());
    }

    @PatchMapping("/users/{id}/toggle-status")
    public ResponseEntity<Void> toggleUserStatus(@PathVariable Long id, @RequestParam boolean active) {
        adminDashboardService.toggleUserStatus(id, active);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/properties")
    public ResponseEntity<List<PropertyResponseDto>> getAllProperties() {
        return ResponseEntity.ok(adminDashboardService.getAllPropertiesForAdmin());
    }

    @GetMapping("/duplicates")
    public ResponseEntity<List<DuplicateFlagDto>> getDuplicateFlags() {
        return ResponseEntity.ok(duplicateDetectionService.getPendingDuplicateFlags());
    }

    @PutMapping("/duplicates/{id}/resolve")
    public ResponseEntity<Void> resolveDuplicateFlag(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        String statusStr = body.get("status");
        DuplicateStatus status = statusStr != null ? DuplicateStatus.valueOf(statusStr) : DuplicateStatus.RESOLVED_LEGITIMATE;
        duplicateDetectionService.resolveDuplicateFlag(id, status);
        return ResponseEntity.ok().build();
    }
}

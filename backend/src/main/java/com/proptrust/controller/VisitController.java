package com.proptrust.controller;

import com.proptrust.dto.VisitRequestDto;
import com.proptrust.dto.VisitResponseDto;
import com.proptrust.entity.VisitStatus;
import com.proptrust.service.VisitService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/visits")
public class VisitController {

    private final VisitService visitService;

    public VisitController(VisitService visitService) {
        this.visitService = visitService;
    }

    @PostMapping
    public ResponseEntity<VisitResponseDto> scheduleVisit(@Valid @RequestBody VisitRequestDto request) {
        return ResponseEntity.ok(visitService.scheduleVisit(request));
    }

    @GetMapping("/my")
    public ResponseEntity<List<VisitResponseDto>> getUserVisits() {
        return ResponseEntity.ok(visitService.getUserVisits());
    }

    @GetMapping("/owner")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<List<VisitResponseDto>> getOwnerVisits() {
        return ResponseEntity.ok(visitService.getOwnerVisits());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<VisitResponseDto> updateVisitStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        String statusStr = body.get("status");
        if (statusStr == null) {
            throw new IllegalArgumentException("status is required");
        }
        VisitStatus status = VisitStatus.valueOf(statusStr);
        String ownerNotes = body.get("ownerNotes");
        return ResponseEntity.ok(visitService.updateVisitStatus(id, status, ownerNotes));
    }
}

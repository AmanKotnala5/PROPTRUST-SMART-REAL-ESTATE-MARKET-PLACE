package com.proptrust.controller;

import com.proptrust.dto.EnquiryRequestDto;
import com.proptrust.dto.EnquiryResponseDto;
import com.proptrust.entity.EnquiryStatus;
import com.proptrust.service.EnquiryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/enquiries")
public class EnquiryController {

    private final EnquiryService enquiryService;

    public EnquiryController(EnquiryService enquiryService) {
        this.enquiryService = enquiryService;
    }

    @PostMapping
    public ResponseEntity<EnquiryResponseDto> submitEnquiry(@Valid @RequestBody EnquiryRequestDto request) {
        return ResponseEntity.ok(enquiryService.sendEnquiry(request));
    }

    @GetMapping("/my")
    public ResponseEntity<List<EnquiryResponseDto>> getUserEnquiries() {
        return ResponseEntity.ok(enquiryService.getUserEnquiries());
    }

    @GetMapping("/owner")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<List<EnquiryResponseDto>> getOwnerEnquiries() {
        return ResponseEntity.ok(enquiryService.getOwnerPropertyEnquiries());
    }

    @PutMapping("/{id}/respond")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<EnquiryResponseDto> respondToEnquiry(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        String reply = body.getOrDefault("reply", "");
        String statusStr = body.get("status");
        EnquiryStatus status = statusStr != null ? EnquiryStatus.valueOf(statusStr) : EnquiryStatus.RESPONDED;
        return ResponseEntity.ok(enquiryService.respondToEnquiry(id, reply, status));
    }
}

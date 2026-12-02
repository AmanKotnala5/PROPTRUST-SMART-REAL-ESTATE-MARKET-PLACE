package com.proptrust.controller;

import com.proptrust.dto.VerificationResponseDto;
import com.proptrust.dto.VerificationReviewDto;
import com.proptrust.entity.VerificationStatus;
import com.proptrust.service.VerificationService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/verification")
public class VerificationController {

    private final VerificationService verificationService;

    public VerificationController(VerificationService verificationService) {
        this.verificationService = verificationService;
    }

    @PostMapping(value = "/property/{propertyId}/upload", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<VerificationResponseDto> uploadVerificationDocs(
            @PathVariable Long propertyId,
            @RequestParam(value = "reraNumber", required = false) String reraNumber,
            @RequestParam(value = "ownershipDoc", required = false) MultipartFile ownershipDoc,
            @RequestParam(value = "identityProof", required = false) MultipartFile identityProof,
            @RequestParam(value = "taxReceipt", required = false) MultipartFile taxReceipt) {

        VerificationResponseDto response = verificationService.submitVerification(
                propertyId, reraNumber, ownershipDoc, identityProof, taxReceipt);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<VerificationResponseDto> getVerificationByProperty(@PathVariable Long propertyId) {
        return ResponseEntity.ok(verificationService.getVerificationByPropertyId(propertyId));
    }

    @GetMapping("/admin/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<VerificationResponseDto>> getAllVerifications(
            @RequestParam(required = false) VerificationStatus status) {
        if (status != null) {
            return ResponseEntity.ok(verificationService.getVerificationsByStatus(status));
        }
        return ResponseEntity.ok(verificationService.getAllVerifications());
    }

    @PutMapping("/admin/{id}/review")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<VerificationResponseDto> reviewVerification(
            @PathVariable Long id,
            @Valid @RequestBody VerificationReviewDto reviewDto) {
        return ResponseEntity.ok(verificationService.reviewVerification(id, reviewDto));
    }
}

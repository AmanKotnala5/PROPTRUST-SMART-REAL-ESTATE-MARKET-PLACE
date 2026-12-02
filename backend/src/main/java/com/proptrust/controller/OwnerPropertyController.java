package com.proptrust.controller;

import com.proptrust.dto.PropertyRequestDto;
import com.proptrust.dto.PropertyResponseDto;
import com.proptrust.entity.AvailabilityStatus;
import com.proptrust.service.PropertyService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/owner/properties")
@PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
public class OwnerPropertyController {

    private final PropertyService propertyService;

    public OwnerPropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping
    public ResponseEntity<List<PropertyResponseDto>> getOwnerProperties() {
        return ResponseEntity.ok(propertyService.getOwnerProperties());
    }

    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<PropertyResponseDto> createPropertyJson(@Valid @RequestBody PropertyRequestDto request) {
        PropertyResponseDto created = propertyService.createProperty(request, null);
        return ResponseEntity.ok(created);
    }

    @PostMapping(consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ResponseEntity<PropertyResponseDto> createPropertyMultipart(
            @Valid @RequestPart("property") PropertyRequestDto request,
            @RequestPart(value = "images", required = false) List<MultipartFile> images) {
        PropertyResponseDto created = propertyService.createProperty(request, images);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PropertyResponseDto> updateProperty(
            @PathVariable Long id,
            @Valid @RequestBody PropertyRequestDto request) {
        return ResponseEntity.ok(propertyService.updateProperty(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/images")
    public ResponseEntity<PropertyResponseDto> uploadImages(
            @PathVariable Long id,
            @RequestParam("images") List<MultipartFile> images) {
        return ResponseEntity.ok(propertyService.uploadPropertyImages(id, images));
    }

    @PostMapping("/{id}/reactivate")
    public ResponseEntity<PropertyResponseDto> reactivateListing(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.reactivateListing(id));
    }

    @PatchMapping("/{id}/availability")
    public ResponseEntity<PropertyResponseDto> updateAvailability(
            @PathVariable Long id,
            @RequestParam AvailabilityStatus status) {
        return ResponseEntity.ok(propertyService.updateAvailabilityStatus(id, status));
    }
}

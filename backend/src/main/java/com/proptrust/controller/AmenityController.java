package com.proptrust.controller;

import com.proptrust.dto.AmenityDto;
import com.proptrust.service.PropertyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/amenities")
public class AmenityController {

    private final PropertyService propertyService;

    public AmenityController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping
    public ResponseEntity<List<AmenityDto>> getAllAmenities() {
        return ResponseEntity.ok(propertyService.getAllAmenities());
    }
}

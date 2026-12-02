package com.proptrust.controller;

import com.proptrust.dto.*;
import com.proptrust.entity.PropertyCategory;
import com.proptrust.entity.PropertyType;
import com.proptrust.service.PropertyService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping
    public ResponseEntity<Page<PropertyResponseDto>> getAllProperties(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) PropertyCategory category,
            @RequestParam(required = false) PropertyType propertyType,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Integer bhk,
            @RequestParam(required = false) Boolean verifiedOnly,
            @RequestParam(required = false, defaultValue = "newest") String sortBy,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "12") int size) {

        PropertySearchFilter filter = new PropertySearchFilter();
        filter.setQuery(query);
        filter.setCity(city);
        filter.setCategory(category);
        filter.setPropertyType(propertyType);
        filter.setMinPrice(minPrice);
        filter.setMaxPrice(maxPrice);
        filter.setBhk(bhk);
        filter.setVerifiedOnly(verifiedOnly);
        filter.setSortBy(sortBy);
        filter.setPage(page);
        filter.setSize(size);

        return ResponseEntity.ok(propertyService.searchProperties(filter));
    }

    @PostMapping("/search")
    public ResponseEntity<Page<PropertyResponseDto>> searchPropertiesAdvanced(@RequestBody PropertySearchFilter filter) {
        return ResponseEntity.ok(propertyService.searchProperties(filter));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropertyResponseDto> getPropertyById(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.getPropertyById(id));
    }

    @GetMapping("/featured")
    public ResponseEntity<List<PropertyResponseDto>> getFeaturedProperties() {
        return ResponseEntity.ok(propertyService.getFeaturedProperties());
    }

    @GetMapping("/recent")
    public ResponseEntity<List<PropertyResponseDto>> getRecentProperties() {
        return ResponseEntity.ok(propertyService.getRecentProperties());
    }
}

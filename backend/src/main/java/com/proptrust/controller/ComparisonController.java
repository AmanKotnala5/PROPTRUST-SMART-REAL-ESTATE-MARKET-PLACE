package com.proptrust.controller;

import com.proptrust.dto.ComparisonResponseDto;
import com.proptrust.service.ComparisonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comparisons")
public class ComparisonController {

    private final ComparisonService comparisonService;

    public ComparisonController(ComparisonService comparisonService) {
        this.comparisonService = comparisonService;
    }

    @PostMapping
    public ResponseEntity<ComparisonResponseDto> compareProperties(@RequestBody Map<String, List<Long>> payload) {
        List<Long> propertyIds = payload.get("propertyIds");
        return ResponseEntity.ok(comparisonService.compareProperties(propertyIds));
    }
}

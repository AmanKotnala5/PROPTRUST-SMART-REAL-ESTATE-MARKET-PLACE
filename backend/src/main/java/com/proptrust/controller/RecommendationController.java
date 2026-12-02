package com.proptrust.controller;

import com.proptrust.dto.RecommendationRequestDto;
import com.proptrust.dto.RecommendationResponseDto;
import com.proptrust.service.RecommendationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @PostMapping
    public ResponseEntity<List<RecommendationResponseDto>> getRecommendations(
            @RequestBody RecommendationRequestDto request) {
        return ResponseEntity.ok(recommendationService.getRecommendations(request));
    }

    @GetMapping("/personalized")
    public ResponseEntity<List<RecommendationResponseDto>> getPersonalizedRecommendations() {
        return ResponseEntity.ok(recommendationService.getPersonalizedRecommendationsForCurrentUser());
    }
}

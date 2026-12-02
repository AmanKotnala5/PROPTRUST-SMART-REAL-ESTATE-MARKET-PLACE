package com.proptrust.controller;

import com.proptrust.dto.CostCalculatorRequestDto;
import com.proptrust.dto.CostCalculatorResponseDto;
import com.proptrust.dto.StateCostConfigDto;
import com.proptrust.service.CostCalculatorService;
import com.proptrust.service.PropertyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calculator")
public class CalculatorController {

    private final CostCalculatorService calculatorService;
    private final PropertyService propertyService;

    public CalculatorController(CostCalculatorService calculatorService, PropertyService propertyService) {
        this.calculatorService = calculatorService;
        this.propertyService = propertyService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<CostCalculatorResponseDto> calculateTotalCost(@Valid @RequestBody CostCalculatorRequestDto request) {
        return ResponseEntity.ok(calculatorService.calculateTotalCost(request));
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<CostCalculatorResponseDto> calculateForProperty(
            @PathVariable Long propertyId,
            @RequestParam(required = false) String stateName,
            @RequestParam(required = false, defaultValue = "MALE") String buyerType,
            @RequestParam(required = false, defaultValue = "80.0") Double loanPercentage,
            @RequestParam(required = false, defaultValue = "8.5") Double interestRate,
            @RequestParam(required = false, defaultValue = "20") Integer tenureYears) {

        return ResponseEntity.ok(calculatorService.calculateForProperty(
                propertyId, stateName, buyerType, loanPercentage, interestRate, tenureYears));
    }

    @GetMapping("/states")
    public ResponseEntity<List<StateCostConfigDto>> getStateConfigs() {
        return ResponseEntity.ok(propertyService.getAllStateConfigs());
    }
}

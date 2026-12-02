package com.proptrust.service;

import com.proptrust.dto.CostCalculatorRequestDto;
import com.proptrust.dto.CostCalculatorResponseDto;

public interface CostCalculatorService {
    CostCalculatorResponseDto calculateTotalCost(CostCalculatorRequestDto request);
    CostCalculatorResponseDto calculateForProperty(Long propertyId, String stateName, String buyerType, Double loanPercentage, Double interestRate, Integer tenureYears);
}

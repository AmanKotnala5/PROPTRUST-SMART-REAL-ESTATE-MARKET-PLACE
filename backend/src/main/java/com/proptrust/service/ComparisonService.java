package com.proptrust.service;

import com.proptrust.dto.ComparisonResponseDto;

import java.util.List;

public interface ComparisonService {
    ComparisonResponseDto compareProperties(List<Long> propertyIds);
}

package com.proptrust.service.impl;

import com.proptrust.dto.ComparisonResponseDto;
import com.proptrust.dto.PropertyResponseDto;
import com.proptrust.entity.Property;
import com.proptrust.exception.BadRequestException;
import com.proptrust.repository.PropertyRepository;
import com.proptrust.service.ComparisonService;
import com.proptrust.service.PropertyService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class ComparisonServiceImpl implements ComparisonService {

    private final PropertyRepository propertyRepository;
    private final PropertyService propertyService;

    public ComparisonServiceImpl(PropertyRepository propertyRepository, PropertyService propertyService) {
        this.propertyRepository = propertyRepository;
        this.propertyService = propertyService;
    }

    @Override
    @Transactional(readOnly = true)
    public ComparisonResponseDto compareProperties(List<Long> propertyIds) {
        if (propertyIds == null || propertyIds.size() < 2 || propertyIds.size() > 4) {
            throw new BadRequestException("Please select between 2 and 4 properties to compare");
        }

        List<Property> properties = propertyRepository.findAllById(propertyIds);
        if (properties.size() < 2) {
            throw new BadRequestException("At least two valid properties are required for comparison");
        }

        List<PropertyResponseDto> dtos = new ArrayList<>();
        Set<String> allAmenityNames = new LinkedHashSet<>();

        for (Property p : properties) {
            PropertyResponseDto dto = propertyService.mapToResponseDto(p);
            dtos.add(dto);
            if (p.getAmenities() != null) {
                p.getAmenities().forEach(a -> allAmenityNames.add(a.getName()));
            }
        }

        return new ComparisonResponseDto(dtos, new ArrayList<>(allAmenityNames));
    }
}

package com.proptrust.dto;

import java.util.ArrayList;
import java.util.List;

public class ComparisonResponseDto {

    private List<PropertyResponseDto> properties = new ArrayList<>();
    private List<String> allAmenityNames = new ArrayList<>();

    public ComparisonResponseDto() {}

    public ComparisonResponseDto(List<PropertyResponseDto> properties, List<String> allAmenityNames) {
        this.properties = properties;
        this.allAmenityNames = allAmenityNames;
    }

    public List<PropertyResponseDto> getProperties() {
        return properties;
    }

    public void setProperties(List<PropertyResponseDto> properties) {
        this.properties = properties;
    }

    public List<String> getAllAmenityNames() {
        return allAmenityNames;
    }

    public void setAllAmenityNames(List<String> allAmenityNames) {
        this.allAmenityNames = allAmenityNames;
    }
}

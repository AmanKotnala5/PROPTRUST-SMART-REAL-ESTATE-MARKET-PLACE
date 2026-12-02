package com.proptrust.dto;

public class RecommendationResponseDto {

    private PropertyResponseDto property;
    private Double matchScore; // 0 - 100
    private String matchSummary;
    private Double budgetScore;
    private Double locationScore;
    private Double categoryScore;
    private Double bhkScore;
    private Double amenitiesScore;

    public RecommendationResponseDto() {}

    public PropertyResponseDto getProperty() {
        return property;
    }

    public void setProperty(PropertyResponseDto property) {
        this.property = property;
    }

    public Double getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(Double matchScore) {
        this.matchScore = matchScore;
    }

    public String getMatchSummary() {
        return matchSummary;
    }

    public void setMatchSummary(String matchSummary) {
        this.matchSummary = matchSummary;
    }

    public Double getBudgetScore() {
        return budgetScore;
    }

    public void setBudgetScore(Double budgetScore) {
        this.budgetScore = budgetScore;
    }

    public Double getLocationScore() {
        return locationScore;
    }

    public void setLocationScore(Double locationScore) {
        this.locationScore = locationScore;
    }

    public Double getCategoryScore() {
        return categoryScore;
    }

    public void setCategoryScore(Double categoryScore) {
        this.categoryScore = categoryScore;
    }

    public Double getBhkScore() {
        return bhkScore;
    }

    public void setBhkScore(Double bhkScore) {
        this.bhkScore = bhkScore;
    }

    public Double getAmenitiesScore() {
        return amenitiesScore;
    }

    public void setAmenitiesScore(Double amenitiesScore) {
        this.amenitiesScore = amenitiesScore;
    }
}

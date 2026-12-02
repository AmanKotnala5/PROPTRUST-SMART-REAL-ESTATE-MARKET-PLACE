package com.proptrust.dto;

import com.proptrust.entity.PropertyCategory;
import java.math.BigDecimal;
import java.util.List;

public class RecommendationRequestDto {

    private BigDecimal minBudget;
    private BigDecimal maxBudget;
    private String preferredCity;
    private PropertyCategory category;
    private Integer preferredBhk;
    private List<Long> preferredAmenityIds;

    public RecommendationRequestDto() {}

    public BigDecimal getMinBudget() {
        return minBudget;
    }

    public void setMinBudget(BigDecimal minBudget) {
        this.minBudget = minBudget;
    }

    public BigDecimal getMaxBudget() {
        return maxBudget;
    }

    public void setMaxBudget(BigDecimal maxBudget) {
        this.maxBudget = maxBudget;
    }

    public String getPreferredCity() {
        return preferredCity;
    }

    public void setPreferredCity(String preferredCity) {
        this.preferredCity = preferredCity;
    }

    public PropertyCategory getCategory() {
        return category;
    }

    public void setCategory(PropertyCategory category) {
        this.category = category;
    }

    public Integer getPreferredBhk() {
        return preferredBhk;
    }

    public void setPreferredBhk(Integer preferredBhk) {
        this.preferredBhk = preferredBhk;
    }

    public List<Long> getPreferredAmenityIds() {
        return preferredAmenityIds;
    }

    public void setPreferredAmenityIds(List<Long> preferredAmenityIds) {
        this.preferredAmenityIds = preferredAmenityIds;
    }
}

package com.proptrust.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public class CostCalculatorRequestDto {

    @NotNull(message = "Property price is required")
    @Positive(message = "Property price must be positive")
    private BigDecimal propertyPrice;

    private String stateName = "Maharashtra";

    private String buyerType = "MALE"; // MALE, FEMALE, JOINT

    private BigDecimal furnishingCost = BigDecimal.ZERO;

    private BigDecimal maintenanceDeposit = BigDecimal.ZERO;

    private BigDecimal legalAndOtherExpenses = BigDecimal.ZERO;

    private Double brokeragePercentage;

    private Double loanPercentage = 80.0; // Default 80% LTV

    private Double annualInterestRate = 8.5; // Default 8.5%

    private Integer loanTenureYears = 20; // Default 20 years

    public CostCalculatorRequestDto() {}

    public BigDecimal getPropertyPrice() {
        return propertyPrice;
    }

    public void setPropertyPrice(BigDecimal propertyPrice) {
        this.propertyPrice = propertyPrice;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public String getBuyerType() {
        return buyerType;
    }

    public void setBuyerType(String buyerType) {
        this.buyerType = buyerType;
    }

    public BigDecimal getFurnishingCost() {
        return furnishingCost;
    }

    public void setFurnishingCost(BigDecimal furnishingCost) {
        this.furnishingCost = furnishingCost;
    }

    public BigDecimal getMaintenanceDeposit() {
        return maintenanceDeposit;
    }

    public void setMaintenanceDeposit(BigDecimal maintenanceDeposit) {
        this.maintenanceDeposit = maintenanceDeposit;
    }

    public BigDecimal getLegalAndOtherExpenses() {
        return legalAndOtherExpenses;
    }

    public void setLegalAndOtherExpenses(BigDecimal legalAndOtherExpenses) {
        this.legalAndOtherExpenses = legalAndOtherExpenses;
    }

    public Double getBrokeragePercentage() {
        return brokeragePercentage;
    }

    public void setBrokeragePercentage(Double brokeragePercentage) {
        this.brokeragePercentage = brokeragePercentage;
    }

    public Double getLoanPercentage() {
        return loanPercentage;
    }

    public void setLoanPercentage(Double loanPercentage) {
        this.loanPercentage = loanPercentage;
    }

    public Double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(Double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public Integer getLoanTenureYears() {
        return loanTenureYears;
    }

    public void setLoanTenureYears(Integer loanTenureYears) {
        this.loanTenureYears = loanTenureYears;
    }
}

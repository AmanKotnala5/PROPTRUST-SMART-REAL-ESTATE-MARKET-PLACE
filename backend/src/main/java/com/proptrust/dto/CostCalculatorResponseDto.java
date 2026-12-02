package com.proptrust.dto;

import java.math.BigDecimal;

public class CostCalculatorResponseDto {

    private BigDecimal propertyPrice;
    private String stateName;
    private String buyerType;

    // Rates used
    private Double stampDutyRatePct;
    private Double registrationRatePct;
    private Double brokerageRatePct;

    // Calculated expense amounts
    private BigDecimal stampDutyAmount;
    private BigDecimal registrationAmount;
    private BigDecimal brokerageAmount;
    private BigDecimal furnishingCost;
    private BigDecimal maintenanceDeposit;
    private BigDecimal legalAndOtherExpenses;
    private BigDecimal totalAdditionalExpenses;
    private BigDecimal totalEstimatedPurchaseCost;

    // Loan & EMI summary
    private BigDecimal downPaymentAmount;
    private BigDecimal loanAmount;
    private Double annualInterestRate;
    private Integer loanTenureYears;
    private BigDecimal monthlyEmi;
    private BigDecimal totalInterestPayable;
    private BigDecimal totalLoanRepayment;

    private String disclaimer = "PropTrust Estimate: All calculated values are estimates for financial planning. Actual stamp duty, registration charges, and loan terms may vary according to municipal guidelines, sub-registrar jurisdictions, and bank credit appraisals.";

    public CostCalculatorResponseDto() {}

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

    public Double getStampDutyRatePct() {
        return stampDutyRatePct;
    }

    public void setStampDutyRatePct(Double stampDutyRatePct) {
        this.stampDutyRatePct = stampDutyRatePct;
    }

    public Double getRegistrationRatePct() {
        return registrationRatePct;
    }

    public void setRegistrationRatePct(Double registrationRatePct) {
        this.registrationRatePct = registrationRatePct;
    }

    public Double getBrokerageRatePct() {
        return brokerageRatePct;
    }

    public void setBrokerageRatePct(Double brokerageRatePct) {
        this.brokerageRatePct = brokerageRatePct;
    }

    public BigDecimal getStampDutyAmount() {
        return stampDutyAmount;
    }

    public void setStampDutyAmount(BigDecimal stampDutyAmount) {
        this.stampDutyAmount = stampDutyAmount;
    }

    public BigDecimal getRegistrationAmount() {
        return registrationAmount;
    }

    public void setRegistrationAmount(BigDecimal registrationAmount) {
        this.registrationAmount = registrationAmount;
    }

    public BigDecimal getBrokerageAmount() {
        return brokerageAmount;
    }

    public void setBrokerageAmount(BigDecimal brokerageAmount) {
        this.brokerageAmount = brokerageAmount;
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

    public BigDecimal getTotalAdditionalExpenses() {
        return totalAdditionalExpenses;
    }

    public void setTotalAdditionalExpenses(BigDecimal totalAdditionalExpenses) {
        this.totalAdditionalExpenses = totalAdditionalExpenses;
    }

    public BigDecimal getTotalEstimatedPurchaseCost() {
        return totalEstimatedPurchaseCost;
    }

    public void setTotalEstimatedPurchaseCost(BigDecimal totalEstimatedPurchaseCost) {
        this.totalEstimatedPurchaseCost = totalEstimatedPurchaseCost;
    }

    public BigDecimal getDownPaymentAmount() {
        return downPaymentAmount;
    }

    public void setDownPaymentAmount(BigDecimal downPaymentAmount) {
        this.downPaymentAmount = downPaymentAmount;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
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

    public BigDecimal getMonthlyEmi() {
        return monthlyEmi;
    }

    public void setMonthlyEmi(BigDecimal monthlyEmi) {
        this.monthlyEmi = monthlyEmi;
    }

    public BigDecimal getTotalInterestPayable() {
        return totalInterestPayable;
    }

    public void setTotalInterestPayable(BigDecimal totalInterestPayable) {
        this.totalInterestPayable = totalInterestPayable;
    }

    public BigDecimal getTotalLoanRepayment() {
        return totalLoanRepayment;
    }

    public void setTotalLoanRepayment(BigDecimal totalLoanRepayment) {
        this.totalLoanRepayment = totalLoanRepayment;
    }

    public String getDisclaimer() {
        return disclaimer;
    }

    public void setDisclaimer(String disclaimer) {
        this.disclaimer = disclaimer;
    }
}

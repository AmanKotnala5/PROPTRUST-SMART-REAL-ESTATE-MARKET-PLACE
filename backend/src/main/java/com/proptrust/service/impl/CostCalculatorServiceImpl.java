package com.proptrust.service.impl;

import com.proptrust.dto.CostCalculatorRequestDto;
import com.proptrust.dto.CostCalculatorResponseDto;
import com.proptrust.entity.Property;
import com.proptrust.entity.StateCostConfig;
import com.proptrust.exception.ResourceNotFoundException;
import com.proptrust.repository.PropertyRepository;
import com.proptrust.repository.StateCostConfigRepository;
import com.proptrust.service.CostCalculatorService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CostCalculatorServiceImpl implements CostCalculatorService {

    private final StateCostConfigRepository stateConfigRepository;
    private final PropertyRepository propertyRepository;

    public CostCalculatorServiceImpl(StateCostConfigRepository stateConfigRepository,
                                     PropertyRepository propertyRepository) {
        this.stateConfigRepository = stateConfigRepository;
        this.propertyRepository = propertyRepository;
    }

    @Override
    public CostCalculatorResponseDto calculateTotalCost(CostCalculatorRequestDto req) {
        BigDecimal price = req.getPropertyPrice();
        String stateName = req.getStateName() != null ? req.getStateName() : "Maharashtra";
        String buyerType = req.getBuyerType() != null ? req.getBuyerType().toUpperCase() : "MALE";

        StateCostConfig config = stateConfigRepository.findByStateNameIgnoreCase(stateName)
                .orElseGet(() -> new StateCostConfig(stateName,
                        new BigDecimal("6.0"), new BigDecimal("5.0"), new BigDecimal("5.5"),
                        new BigDecimal("1.0"), new BigDecimal("1.0")));

        // Determine stamp duty rate based on buyer type
        BigDecimal stampDutyPct;
        if ("FEMALE".equals(buyerType)) {
            stampDutyPct = config.getStampDutyFemalePct();
        } else if ("JOINT".equals(buyerType)) {
            stampDutyPct = config.getStampDutyJointPct();
        } else {
            stampDutyPct = config.getStampDutyMalePct();
        }

        BigDecimal registrationPct = config.getRegistrationFeePct();
        BigDecimal brokeragePct = req.getBrokeragePercentage() != null ?
                BigDecimal.valueOf(req.getBrokeragePercentage()) : config.getStandardBrokeragePct();

        // 1. Stamp duty calculation
        BigDecimal stampDutyAmount = price.multiply(stampDutyPct)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        // 2. Registration calculation
        BigDecimal registrationAmount = price.multiply(registrationPct)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        // Standard cap on registration in many states (e.g. ₹30,000 max if applicable, or actual rate)
        if (registrationAmount.compareTo(BigDecimal.valueOf(30000)) > 0 && "Maharashtra".equalsIgnoreCase(stateName)) {
            registrationAmount = BigDecimal.valueOf(30000);
        }

        // 3. Brokerage calculation
        BigDecimal brokerageAmount = price.multiply(brokeragePct)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        // 4. Other expenses
        BigDecimal furnishing = req.getFurnishingCost() != null ? req.getFurnishingCost() : BigDecimal.ZERO;
        BigDecimal maintenance = req.getMaintenanceDeposit() != null ? req.getMaintenanceDeposit() : BigDecimal.ZERO;
        BigDecimal legal = req.getLegalAndOtherExpenses() != null ? req.getLegalAndOtherExpenses() : BigDecimal.valueOf(15000); // Standard advocate/notary charges

        BigDecimal totalAdditional = stampDutyAmount
                .add(registrationAmount)
                .add(brokerageAmount)
                .add(furnishing)
                .add(maintenance)
                .add(legal);

        BigDecimal totalPurchaseCost = price.add(totalAdditional);

        // 5. Loan & EMI calculation
        double loanPct = req.getLoanPercentage() != null ? req.getLoanPercentage() : 80.0;
        BigDecimal loanAmount = price.multiply(BigDecimal.valueOf(loanPct))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        BigDecimal downPayment = totalPurchaseCost.subtract(loanAmount);

        double interestRate = req.getAnnualInterestRate() != null ? req.getAnnualInterestRate() : 8.5;
        int tenureYears = req.getLoanTenureYears() != null ? req.getLoanTenureYears() : 20;
        int tenureMonths = tenureYears * 12;

        double monthlyRate = (interestRate / 100.0) / 12.0;
        double pLoan = loanAmount.doubleValue();

        double emi = 0.0;
        if (pLoan > 0 && monthlyRate > 0 && tenureMonths > 0) {
            emi = (pLoan * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths)) /
                    (Math.pow(1 + monthlyRate, tenureMonths) - 1);
        }

        BigDecimal monthlyEmi = BigDecimal.valueOf(emi).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalLoanRepayment = monthlyEmi.multiply(BigDecimal.valueOf(tenureMonths));
        BigDecimal totalInterestPayable = totalLoanRepayment.subtract(loanAmount);

        // Build Response
        CostCalculatorResponseDto res = new CostCalculatorResponseDto();
        res.setPropertyPrice(price);
        res.setStateName(stateName);
        res.setBuyerType(buyerType);

        res.setStampDutyRatePct(stampDutyPct.doubleValue());
        res.setRegistrationRatePct(registrationPct.doubleValue());
        res.setBrokerageRatePct(brokeragePct.doubleValue());

        res.setStampDutyAmount(stampDutyAmount);
        res.setRegistrationAmount(registrationAmount);
        res.setBrokerageAmount(brokerageAmount);
        res.setFurnishingCost(furnishing);
        res.setMaintenanceDeposit(maintenance);
        res.setLegalAndOtherExpenses(legal);
        res.setTotalAdditionalExpenses(totalAdditional);
        res.setTotalEstimatedPurchaseCost(totalPurchaseCost);

        res.setDownPaymentAmount(downPayment);
        res.setLoanAmount(loanAmount);
        res.setAnnualInterestRate(interestRate);
        res.setLoanTenureYears(tenureYears);
        res.setMonthlyEmi(monthlyEmi);
        res.setTotalInterestPayable(totalInterestPayable);
        res.setTotalLoanRepayment(totalLoanRepayment);

        return res;
    }

    @Override
    public CostCalculatorResponseDto calculateForProperty(Long propertyId, String stateName, String buyerType,
                                                          Double loanPercentage, Double interestRate, Integer tenureYears) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with ID: " + propertyId));

        CostCalculatorRequestDto req = new CostCalculatorRequestDto();
        req.setPropertyPrice(property.getPrice());
        req.setStateName(stateName != null ? stateName : property.getState());
        req.setBuyerType(buyerType != null ? buyerType : "MALE");
        req.setMaintenanceDeposit(property.getMaintenanceCharges() != null ? property.getMaintenanceCharges().multiply(BigDecimal.valueOf(12)) : BigDecimal.ZERO);
        req.setLoanPercentage(loanPercentage != null ? loanPercentage : 80.0);
        req.setAnnualInterestRate(interestRate != null ? interestRate : 8.5);
        req.setLoanTenureYears(tenureYears != null ? tenureYears : 20);

        return calculateTotalCost(req);
    }
}

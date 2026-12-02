package com.proptrust.dto;

import java.math.BigDecimal;

public class StateCostConfigDto {

    private Long id;
    private String stateName;
    private BigDecimal stampDutyMalePct;
    private BigDecimal stampDutyFemalePct;
    private BigDecimal stampDutyJointPct;
    private BigDecimal registrationFeePct;
    private BigDecimal standardBrokeragePct;

    public StateCostConfigDto() {}

    public StateCostConfigDto(Long id, String stateName, BigDecimal stampDutyMalePct, BigDecimal stampDutyFemalePct,
                              BigDecimal stampDutyJointPct, BigDecimal registrationFeePct, BigDecimal standardBrokeragePct) {
        this.id = id;
        this.stateName = stateName;
        this.stampDutyMalePct = stampDutyMalePct;
        this.stampDutyFemalePct = stampDutyFemalePct;
        this.stampDutyJointPct = stampDutyJointPct;
        this.registrationFeePct = registrationFeePct;
        this.standardBrokeragePct = standardBrokeragePct;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public BigDecimal getStampDutyMalePct() {
        return stampDutyMalePct;
    }

    public void setStampDutyMalePct(BigDecimal stampDutyMalePct) {
        this.stampDutyMalePct = stampDutyMalePct;
    }

    public BigDecimal getStampDutyFemalePct() {
        return stampDutyFemalePct;
    }

    public void setStampDutyFemalePct(BigDecimal stampDutyFemalePct) {
        this.stampDutyFemalePct = stampDutyFemalePct;
    }

    public BigDecimal getStampDutyJointPct() {
        return stampDutyJointPct;
    }

    public void setStampDutyJointPct(BigDecimal stampDutyJointPct) {
        this.stampDutyJointPct = stampDutyJointPct;
    }

    public BigDecimal getRegistrationFeePct() {
        return registrationFeePct;
    }

    public void setRegistrationFeePct(BigDecimal registrationFeePct) {
        this.registrationFeePct = registrationFeePct;
    }

    public BigDecimal getStandardBrokeragePct() {
        return standardBrokeragePct;
    }

    public void setStandardBrokeragePct(BigDecimal standardBrokeragePct) {
        this.standardBrokeragePct = standardBrokeragePct;
    }
}

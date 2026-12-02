package com.proptrust.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "state_cost_configs")
public class StateCostConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "state_name", nullable = false, unique = true, length = 80)
    private String stateName;

    @Column(name = "stamp_duty_male_pct", nullable = false, precision = 5, scale = 2)
    private BigDecimal stampDutyMalePct;

    @Column(name = "stamp_duty_female_pct", nullable = false, precision = 5, scale = 2)
    private BigDecimal stampDutyFemalePct;

    @Column(name = "stamp_duty_joint_pct", nullable = false, precision = 5, scale = 2)
    private BigDecimal stampDutyJointPct;

    @Column(name = "registration_fee_pct", nullable = false, precision = 5, scale = 2)
    private BigDecimal registrationFeePct;

    @Column(name = "standard_brokerage_pct", nullable = false, precision = 5, scale = 2)
    private BigDecimal standardBrokeragePct;

    public StateCostConfig() {}

    public StateCostConfig(String stateName, BigDecimal stampDutyMalePct, BigDecimal stampDutyFemalePct,
                           BigDecimal stampDutyJointPct, BigDecimal registrationFeePct, BigDecimal standardBrokeragePct) {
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

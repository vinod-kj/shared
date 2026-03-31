package com.ybl.ypp.shared.domain;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import javax.persistence.*;
import javax.validation.constraints.*;

import java.io.Serializable;
import java.time.Instant;

import com.ybl.ypp.shared.enumeration.RangeTypeEnum;

/**
 * A CommonCounterSetup.
 */
@Entity
@Table(name = "common_counter_setup")
public class CommonCounterConfiguration extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "purpose", nullable = false)
    private String purpose;

    @Column(name = "short_txn_type")
    private String shortTxnType;

    @Column(name = "jhi_range")
    private String range;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "range_type", nullable = false, unique = true)
    private RangeTypeEnum rangeType;
    
    @Column(name = "jhi_range_length")
    private Integer rangLength;

    @Column(name = "max_value")
    private Integer maxValue;

    @Column(name = "running_seq")
    private Integer runningSeq;

    @Size(max = 1024)
    @Column(name = "remarks", length = 1024)
    private String remarks;

    @Column(name = "critical_limit")
    private String criticalLimit;

    @Column(name = "early_limit")
    private String earlyLimit;
    
    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPurpose() {
        return purpose;
    }

    public CommonCounterConfiguration purpose(String purpose) {
        this.purpose = purpose;
        return this;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getShortTxnType() {
        return shortTxnType;
    }

    public CommonCounterConfiguration shortTxnType(String shortTxnType) {
        this.shortTxnType = shortTxnType;
        return this;
    }

    public void setShortTxnType(String shortTxnType) {
        this.shortTxnType = shortTxnType;
    }

    public String getRange() {
        return range;
    }

    public CommonCounterConfiguration range(String range) {
        this.range = range;
        return this;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public RangeTypeEnum getRangeType() {
        return rangeType;
    }

    public CommonCounterConfiguration rangeType(RangeTypeEnum rangeType) {
        this.rangeType = rangeType;
        return this;
    }

    public void setRangeType(RangeTypeEnum rangeType) {
        this.rangeType = rangeType;
    }

    public Integer getMaxValue() {
        return maxValue;
    }

    public CommonCounterConfiguration maxValue(Integer maxValue) {
        this.maxValue = maxValue;
        return this;
    }

    public void setMaxValue(Integer maxValue) {
        this.maxValue = maxValue;
    }

    public Integer getRunningSeq() {
        return runningSeq;
    }

    public CommonCounterConfiguration runningSeq(Integer runningSeq) {
        this.runningSeq = runningSeq;
        return this;
    }

    public void setRunningSeq(Integer runningSeq) {
        this.runningSeq = runningSeq;
    }

    public String getRemarks() {
        return remarks;
    }

    public CommonCounterConfiguration remarks(String remarks) {
        this.remarks = remarks;
        return this;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    public String getCriticalLimit() {
		return criticalLimit;
	}

	public void setCriticalLimit(String criticalLimit) {
		this.criticalLimit = criticalLimit;
	}

	public String getEarlyLimit() {
		return earlyLimit;
	}

	public void setEarlyLimit(String earlyLimit) {
		this.earlyLimit = earlyLimit;
	}

	public Integer getRangLength() {
		return rangLength;
	}

	public void setRangLength(Integer rangLength) {
		this.rangLength = rangLength;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonCounterConfiguration)) {
            return false;
        }
        return id != null && id.equals(((CommonCounterConfiguration) o).id);
    }

	@Override
    public int hashCode() {
        return 31;
    }

    @Override
    public String toString() {
        return "CommonCounterSetup{" +
            "id=" + getId() +
            ", purpose='" + getPurpose() + "'" +
            ", shortTxnType='" + getShortTxnType() + "'" +
            ", range='" + getRange() + "'" +
            ", rangeType='" + getRangeType() + "'" +
            ", maxValue=" + getMaxValue() +
            ", runningSeq=" + getRunningSeq() +
            ", remarks='" + getRemarks() + "'" +
            "}";
    }
}

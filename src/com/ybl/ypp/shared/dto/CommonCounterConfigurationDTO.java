package com.ybl.ypp.shared.dto;
import java.time.Instant;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;
import com.ybl.ypp.shared.enumeration.RangeTypeEnum;

/**
 * A DTO for the {@link com.ybl.ypp.domain.CommonCounterConfiguration} entity.
 */
public class CommonCounterConfigurationDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    private String purpose;

    private String shortTxnType;

    private String range;

    @NotNull
    private RangeTypeEnum rangeType;

    private Integer maxValue;

    private Integer runningSeq;

    @Size(max = 1024)
    private String remarks;

    private String createdBy;

    private Instant createdDate;

    private Instant lastModifiedDate;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getShortTxnType() {
        return shortTxnType;
    }

    public void setShortTxnType(String shortTxnType) {
        this.shortTxnType = shortTxnType;
    }

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public RangeTypeEnum getRangeType() {
        return rangeType;
    }

    public void setRangeType(RangeTypeEnum rangeType) {
        this.rangeType = rangeType;
    }

    public Integer getMaxValue() {
        return maxValue;
    }

    public void setMaxValue(Integer maxValue) {
        this.maxValue = maxValue;
    }

    public Integer getRunningSeq() {
        return runningSeq;
    }

    public void setRunningSeq(Integer runningSeq) {
        this.runningSeq = runningSeq;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        CommonCounterConfigurationDTO commonCounterSetupDTO = (CommonCounterConfigurationDTO) o;
        if (commonCounterSetupDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), commonCounterSetupDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "CommonCounterSetupDTO{" +
            "id=" + getId() +
            ", purpose='" + getPurpose() + "'" +
            ", shortTxnType='" + getShortTxnType() + "'" +
            ", range='" + getRange() + "'" +
            ", rangeType='" + getRangeType() + "'" +
            ", maxValue=" + getMaxValue() +
            ", runningSeq=" + getRunningSeq() +
            ", remarks='" + getRemarks() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}

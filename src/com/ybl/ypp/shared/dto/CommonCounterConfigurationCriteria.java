package com.ybl.ypp.shared.dto;

import java.io.Serializable;
import java.util.Objects;
import io.github.jhipster.service.Criteria;
import com.ybl.ypp.shared.enumeration.RangeTypeEnum;

import io.github.jhipster.service.filter.BooleanFilter;
import io.github.jhipster.service.filter.DoubleFilter;
import io.github.jhipster.service.filter.Filter;
import io.github.jhipster.service.filter.FloatFilter;
import io.github.jhipster.service.filter.IntegerFilter;
import io.github.jhipster.service.filter.LongFilter;
import io.github.jhipster.service.filter.StringFilter;
import io.github.jhipster.service.filter.InstantFilter;

/**
 * Criteria class for the {@link com.ybl.ypp.domain.CommonCounterConfiguration} entity. This class is used
 * in {@link com.ybl.ypp.web.rest.CommonCounterSetupResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /common-counter-setups?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class CommonCounterConfigurationCriteria implements Serializable, Criteria {
    /**
     * Class for filtering RangeTypeEnum
     */
    public static class RangeTypeEnumFilter extends Filter<RangeTypeEnum> {

        public RangeTypeEnumFilter() {
        }

        public RangeTypeEnumFilter(RangeTypeEnumFilter filter) {
            super(filter);
        }

        @Override
        public RangeTypeEnumFilter copy() {
            return new RangeTypeEnumFilter(this);
        }

    }
    
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter purpose;

    private StringFilter shortTxnType;

    private StringFilter range;

    private RangeTypeEnumFilter rangeType;

    private IntegerFilter maxValue;

    private IntegerFilter runningSeq;

    private StringFilter remarks;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private InstantFilter lastModifiedDate;

    public CommonCounterConfigurationCriteria(){
    }

    public CommonCounterConfigurationCriteria(CommonCounterConfigurationCriteria other){
        this.id = other.id == null ? null : other.id.copy();
        this.purpose = other.purpose == null ? null : other.purpose.copy();
        this.shortTxnType = other.shortTxnType == null ? null : other.shortTxnType.copy();
        this.range = other.range == null ? null : other.range.copy();
        this.rangeType = other.rangeType == null ? null : other.rangeType.copy();
        this.maxValue = other.maxValue == null ? null : other.maxValue.copy();
        this.runningSeq = other.runningSeq == null ? null : other.runningSeq.copy();
        this.remarks = other.remarks == null ? null : other.remarks.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.lastModifiedDate = other.lastModifiedDate == null ? null : other.lastModifiedDate.copy();
    }

    @Override
    public CommonCounterConfigurationCriteria copy() {
        return new CommonCounterConfigurationCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getPurpose() {
        return purpose;
    }

    public void setPurpose(StringFilter purpose) {
        this.purpose = purpose;
    }

    public StringFilter getShortTxnType() {
        return shortTxnType;
    }

    public void setShortTxnType(StringFilter shortTxnType) {
        this.shortTxnType = shortTxnType;
    }

    public StringFilter getRange() {
        return range;
    }

    public void setRange(StringFilter range) {
        this.range = range;
    }

    public RangeTypeEnumFilter getRangeType() {
        return rangeType;
    }

    public void setRangeType(RangeTypeEnumFilter rangeType) {
        this.rangeType = rangeType;
    }

    public IntegerFilter getMaxValue() {
        return maxValue;
    }

    public void setMaxValue(IntegerFilter maxValue) {
        this.maxValue = maxValue;
    }

    public IntegerFilter getRunningSeq() {
        return runningSeq;
    }

    public void setRunningSeq(IntegerFilter runningSeq) {
        this.runningSeq = runningSeq;
    }

    public StringFilter getRemarks() {
        return remarks;
    }

    public void setRemarks(StringFilter remarks) {
        this.remarks = remarks;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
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
        final CommonCounterConfigurationCriteria that = (CommonCounterConfigurationCriteria) o;
        return
            Objects.equals(id, that.id) &&
            Objects.equals(purpose, that.purpose) &&
            Objects.equals(shortTxnType, that.shortTxnType) &&
            Objects.equals(range, that.range) &&
            Objects.equals(rangeType, that.rangeType) &&
            Objects.equals(maxValue, that.maxValue) &&
            Objects.equals(runningSeq, that.runningSeq) &&
            Objects.equals(remarks, that.remarks) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
        id,
        purpose,
        shortTxnType,
        range,
        rangeType,
        maxValue,
        runningSeq,
        remarks,
        createdBy,
        createdDate,
        lastModifiedDate
        );
    }

    @Override
    public String toString() {
        return "CommonCounterSetupCriteria{" +
                (id != null ? "id=" + id + ", " : "") +
                (purpose != null ? "purpose=" + purpose + ", " : "") +
                (shortTxnType != null ? "shortTxnType=" + shortTxnType + ", " : "") +
                (range != null ? "range=" + range + ", " : "") +
                (rangeType != null ? "rangeType=" + rangeType + ", " : "") +
                (maxValue != null ? "maxValue=" + maxValue + ", " : "") +
                (runningSeq != null ? "runningSeq=" + runningSeq + ", " : "") +
                (remarks != null ? "remarks=" + remarks + ", " : "") +
                (createdBy != null ? "createdBy=" + createdBy + ", " : "") +
                (createdDate != null ? "createdDate=" + createdDate + ", " : "") +
                (lastModifiedDate != null ? "lastModifiedDate=" + lastModifiedDate + ", " : "") +
            "}";
    }

}

package com.ybl.ypp.shared.domain;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import com.ybl.ypp.domain.AbstractAuditTime;
import com.ybl.ypp.shared.enumeration.EarliestEligibleIdTrackerEnum;

import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;

/**
 * A EarliestEligibleIdTracker.
 */
@Entity
@Table(name = "earliest_eligible_id_tracker")
public class EarliestEligibleIdTracker extends AbstractAuditTime implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "category")
    private String category;

    @Enumerated(EnumType.STRING)
    @Column(name = "sub_category")
    private EarliestEligibleIdTrackerEnum subCategory;

    @Column(name = "earliest_eligible_id")
    private Long earliestEligibleId;
    
    @Column(name = "table_name")
    private String tableName;
    
    
    @Column(name = "earliest_eligible_txn_date")
    private Instant txnDate;
    
    @Column(name = "three_day_id")
    private Long threeDayId;
    
    @Column(name = "seven_day_id")
    private Long sevenDayId;


    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public EarliestEligibleIdTracker category(String category) {
        this.category = category;
        return this;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public EarliestEligibleIdTrackerEnum getSubCategory() {
        return subCategory;
    }

    public EarliestEligibleIdTracker subCategory(EarliestEligibleIdTrackerEnum subCategory) {
        this.subCategory = subCategory;
        return this;
    }

    public void setSubCategory(EarliestEligibleIdTrackerEnum subCategory) {
        this.subCategory = subCategory;
    }

    public Long getEarliestEligibleId() {
        return earliestEligibleId;
    }

    public EarliestEligibleIdTracker earliestEligibleId(Long earliestEligibleId) {
        this.earliestEligibleId = earliestEligibleId;
        return this;
    }

    public void setEarliestEligibleId(Long earliestEligibleId) {
        this.earliestEligibleId = earliestEligibleId;
    }
    
    
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    public String getTableName() {
		return tableName;
	}
    
    public EarliestEligibleIdTracker tableName(String tableName) {
        this.tableName = tableName;
        return this;
    }

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public Long getThreeDayId() {
		return threeDayId;
	}

	public void setThreeDayId(Long threeDayId) {
		this.threeDayId = threeDayId;
	}

	public Long getSevenDayId() {
		return sevenDayId;
	}

	public void setSevenDayId(Long sevenDayId) {
		this.sevenDayId = sevenDayId;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EarliestEligibleIdTracker)) {
            return false;
        }
        return id != null && id.equals(((EarliestEligibleIdTracker) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }
    
    

    public Instant getTxnDate() {
		return txnDate;
	}

	public void setTxnDate(Instant txnDate) {
		this.txnDate = txnDate;
	}

	@Override
    public String toString() {
        return "EarliestEligibleIdTracker{" +
            "id=" + getId() +
            ", category='" + getCategory() + "'" +
            ", subCategory='" + getSubCategory() + "'" +
            ", earliestEligibleId=" + getEarliestEligibleId() +
            ", tableName=" + getTableName() +
            ", createdDate=" + getCreatedDate() +
            ", lastModifiedDate=" + getLastModifiedDate() +
            "}";
    }
}

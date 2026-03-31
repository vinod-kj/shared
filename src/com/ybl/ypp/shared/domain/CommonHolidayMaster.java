package com.ybl.ypp.shared.domain;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import com.ybl.ypp.shared.enumeration.*;

import javax.persistence.*;

import java.io.Serializable;


/**
 * A HolidayMaster.
 */
@Entity
@Table(name = "holiday_master")
public class CommonHolidayMaster extends AbstractAuditTime implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "year")
    private String year;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private HolidayMasterTypeEnum type;

    @Column(name = "date")
    private String date;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private HolidayMasterStatusEnum status;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getYear() {
        return year;
    }

    public CommonHolidayMaster year(String year) {
        this.year = year;
        return this;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public HolidayMasterTypeEnum getType() {
		return type;
	}

	public void setType(HolidayMasterTypeEnum type) {
		this.type = type;
	}

	public void setDate(String date) {
		this.date = date;
	}
	
	public String getDate() {
        return date;
    }

    public CommonHolidayMaster date(String date) {
        this.date = date;
        return this;
    }

    public void setDaye(String date) {
        this.date = date;
    }

    public HolidayMasterStatusEnum getStatus() {
        return status;
    }

    public CommonHolidayMaster status(HolidayMasterStatusEnum status) {
        this.status = status;
        return this;
    }

    public void setStatus(HolidayMasterStatusEnum status) {
        this.status = status;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonHolidayMaster)) {
            return false;
        }
        return id != null && id.equals(((CommonHolidayMaster) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
    public String toString() {
        return "HolidayMaster{" +
            "id=" + getId() +
            ", year='" + getYear() + "'" +
            ", type='" + getType() + "'" +
            ", daye='" + getDate() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}

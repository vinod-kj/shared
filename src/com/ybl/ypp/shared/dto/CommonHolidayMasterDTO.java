package com.ybl.ypp.shared.dto;
import java.io.Serializable;
import java.util.Objects;

import com.ybl.ypp.shared.domain.AbstractAuditTime;
import com.ybl.ypp.shared.enumeration.*;

/**
 * A DTO for the {@link com.ybl.ypp.domain.HolidayMaster} entity.
 */
public class CommonHolidayMasterDTO extends AbstractAuditTime implements Serializable {

    private Long id;

    private String year;

    private HolidayMasterTypeEnum type;

    private String date;

    private HolidayMasterStatusEnum status;
    
	public CommonHolidayMasterDTO() {
		
	}

	public CommonHolidayMasterDTO(HolidayMasterTypeEnum type, String date) {
		this.date = date;
		this.type = type;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getYear() {
		return year;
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

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public HolidayMasterStatusEnum getStatus() {
		return status;
	}

	public void setStatus(HolidayMasterStatusEnum status) {
		this.status = status;
	}


	 @Override
	    public String toString() {
	        return "HolidayMasterDTO{" +
	            "id=" + getId() +
	            ", year='" + getYear() + "'" +
	            ", type='" + getType() + "'" +
	            ", daye='" + getDate() + "'" +
	            ", status='" + getStatus() + "'" +
	            "}";
	    }
}

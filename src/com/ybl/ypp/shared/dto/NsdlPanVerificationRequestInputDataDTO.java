package com.ybl.ypp.shared.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NsdlPanVerificationRequestInputDataDTO {
	
	private String pan;
	
    private String name;
	
    private String fathername;
	
    private String dob;
	
	public NsdlPanVerificationRequestInputDataDTO() {}

	public NsdlPanVerificationRequestInputDataDTO(String pan, String name, String fathername, String dob) {
		this.pan = pan;
		this.name = name;
		this.fathername = fathername;
		this.dob = dob;
	}

	public String getPan() {
		return pan;
	}

	public void setPan(String pan) {
		this.pan = pan;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getFathername() {
		return fathername;
	}

	public void setFathername(String fathername) {
		this.fathername = fathername;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	@Override
	public String toString() {
		return "NsdlPanVerificationRequestInputDataDTO [pan=" + pan + ", name=" + name + ", fathername=" + fathername
				+ ", dob=" + dob + "]";
	}

}

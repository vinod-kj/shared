package com.ybl.ypp.shared.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NsdlPanVerificationOutputData {

	@JsonProperty("pan")
	private String pan;

	@JsonProperty("pan_status")
	private String panStatus;

	@JsonProperty("name")
	private String name;

	@JsonProperty("fathername")
	private String fatherName;

	@JsonProperty("dob")
	private String dob;

	@JsonProperty("seeding_status")
	private String seedingStatus;
	
	public NsdlPanVerificationOutputData() {}

	public NsdlPanVerificationOutputData(String pan, String panStatus, String name, 
			String fatherName, String dob, String seedingStatus) {
		super();
		this.pan = pan;
		this.panStatus = panStatus;
		this.name = name;
		this.fatherName = fatherName;
		this.dob = dob;
		this.seedingStatus = seedingStatus;
	}

	public String getPan() {
		return pan;
	}

	public void setPan(String pan) {
		this.pan = pan;
	}

	public String getPanStatus() {
		return panStatus;
	}

	public void setPanStatus(String panStatus) {
		this.panStatus = panStatus;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getSeedingStatus() {
		return seedingStatus;
	}

	public void setSeedingStatus(String seedingStatus) {
		this.seedingStatus = seedingStatus;
	}

	@Override
	public String toString() {
		return "NsdlPanVerificationOutputData [pan=" + pan + ", panStatus=" + panStatus + ", name=" + name
				+ ", fatherName=" + fatherName + ", dob=" + dob + ", seedingStatus="
				+ seedingStatus + "]";
	}

}

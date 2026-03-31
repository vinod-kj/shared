package com.ybl.ypp.shared.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ybl.ypp.shared.domain.CommonPanVerificationDetails;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PanCardCommonResponseDTO {

	private String status;
	private String firstname;
	private String nameOnCard;
	private String panNo;
	private String middlename;
	private String lastname;
	private boolean isNameMatchingRequired = true;

	private CommonPanVerificationDetails panVerificationDetails;
	
	public PanCardCommonResponseDTO() {
	}
	
	public PanCardCommonResponseDTO(String status, String firstname, String lastname, String nameOnCard) {
		this.status = status;
		this.firstname = firstname;
		this.lastname = lastname;
		this.nameOnCard = nameOnCard;
	}
	
	public PanCardCommonResponseDTO(String status, String firstname, String lastname, String nameOnCard, CommonPanVerificationDetails panVerificationDetails) {
		this.status = status;
		this.firstname = firstname;
		this.lastname = lastname;
		this.nameOnCard = nameOnCard;
		this.panVerificationDetails = panVerificationDetails;
	}
	
	public void setStatusNamesAndPanVerificationDetails(String status, String firstname, String lastname, String nameOnCard, CommonPanVerificationDetails panVerificationDetails) {
		this.status = status;
		this.firstname = firstname;
		this.lastname = lastname;
		this.nameOnCard = nameOnCard;
		this.panVerificationDetails = panVerificationDetails;
	}

	public PanCardCommonResponseDTO(String status, String firstname, String nameOnCard) {
		this.status = status;
		this.firstname = firstname;
		this.nameOnCard = nameOnCard;
	}
	
	public PanCardCommonResponseDTO(String status) {
		this.status = status;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getNameOnCard() {
		return nameOnCard;
	}

	public void setNameOnCard(String nameOnCard) {
		this.nameOnCard = nameOnCard;
	}

	public String getPanNo() {
		return panNo;
	}

	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}

	public String getMiddlename() {
		return middlename;
	}

	public void setMiddlename(String middlename) {
		this.middlename = middlename;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public CommonPanVerificationDetails getPanVerificationDetails() {
		return panVerificationDetails;
	}

	public void setPanVerificationDetails(CommonPanVerificationDetails panVerificationDetails) {
		this.panVerificationDetails = panVerificationDetails;
	}

	public boolean isNameMatchingRequired() {
		return isNameMatchingRequired;
	}

	public void setNameMatchingRequired(boolean isNameMatchingRequired) {
		this.isNameMatchingRequired = isNameMatchingRequired;
	}
}

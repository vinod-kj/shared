package com.ybl.ypp.shared.dto;

import org.apache.commons.lang3.StringUtils;

public class BeneficiaryDetails {

	private String beneAccountNumber;
	private String ifscCode;
	private String beneName;
	private String vpa;

	public BeneficiaryDetails() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BeneficiaryDetails(String beneAccountNumber, String ifscCode, String beneName, String vpa) {
		super();
		this.beneAccountNumber = beneAccountNumber;
		this.ifscCode = ifscCode;
		this.beneName = beneName;
		this.vpa = vpa;
	}

	public String getBeneAccountNumber() {
		return StringUtils.defaultString(beneAccountNumber);
	}

	public void setBeneAccountNumber(String beneAccountNumber) {
		this.beneAccountNumber = beneAccountNumber;
	}

	public String getIfscCode() {
		return StringUtils.defaultString(ifscCode);
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getBeneName() {
		return StringUtils.defaultString(beneName);
	}

	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}

	public String getVpa() {
		return StringUtils.defaultString(vpa);
	}

	public void setVpa(String vpa) {
		this.vpa = vpa;
	}

	@Override
	public String toString() {
		return "BeneficiaryDetails [beneAccountNumber=" + beneAccountNumber + ", ifscCode=" + ifscCode + ", beneName="
				+ beneName + ", vpa=" + vpa + "]";
	}

}

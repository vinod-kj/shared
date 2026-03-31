package com.ybl.ypp.shared.dto;

import org.apache.commons.lang3.StringUtils;

public class RemitterDetails {
	
	private String remitterAccountNumber;
	private String remitterIFSCCode;
	private String remitterName;
	private String remitterMode;
	
	public RemitterDetails() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RemitterDetails(String remitterAccountNumber, String remitterIFSCCode, String remitterName,
			String remitterMode) {
		super();
		this.remitterAccountNumber = remitterAccountNumber;
		this.remitterIFSCCode = remitterIFSCCode;
		this.remitterName = remitterName;
		this.remitterMode = remitterMode;
	}

	public String getRemitterAccountNumber() {
		return StringUtils.defaultString(remitterAccountNumber);
	}

	public void setRemitterAccountNumber(String remitterAccountNumber) {
		this.remitterAccountNumber = remitterAccountNumber;
	}

	public String getRemitterIFSCCode() {
		return StringUtils.defaultString(remitterIFSCCode);
	}

	public void setRemitterIFSCCode(String remitterIFSCCode) {
		this.remitterIFSCCode = remitterIFSCCode;
	}

	public String getRemitterName() {
		return StringUtils.defaultString(remitterName);
	}

	public void setRemitterName(String remitterName) {
		this.remitterName = remitterName;
	}

	public String getRemitterMode() {
		return StringUtils.defaultString(remitterMode);
	}

	public void setRemitterMode(String remitterMode) {
		this.remitterMode = remitterMode;
	}

	@Override
	public String toString() {
		return "RemitterDetails [remitterAccountNumber=" + remitterAccountNumber + ", remitterIFSCCode="
				+ remitterIFSCCode + ", remitterName=" + remitterName + ", remitterMode=" + remitterMode + "]";
	}

}

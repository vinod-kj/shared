package com.ybl.ypp.shared.dto;


public class GenerateOtpMessageResponseDTO {
	
	private String otpToken;
	
	private String responseMessage;

	private String validityInSec;
	
	private String resendOtpTime;
	
	private boolean isCaptchaRequired;
	
	private String title;

	public GenerateOtpMessageResponseDTO() {
	}

	public GenerateOtpMessageResponseDTO(String otpToken,String responseMessage,String validity, boolean isCaptchaRequired) {
		this.otpToken = otpToken;
		this.responseMessage = responseMessage;
		this.validityInSec = validity;
		this.isCaptchaRequired = isCaptchaRequired;
	}
	
	public GenerateOtpMessageResponseDTO(boolean isCaptchaRequired,String message,String title) {
		this.isCaptchaRequired = isCaptchaRequired;
		this.responseMessage = message;
		this.title = title;
	}
	
	public GenerateOtpMessageResponseDTO(String message) {
		this.responseMessage = message;
	}

	public String getOtpToken() {
		return otpToken;
	}

	public void setOtpToken(String otpToken) {
		this.otpToken = otpToken;
	}

	public String getResponseMessage() {
		return responseMessage;
	}

	public void setResponseMessage(String responseMessage) {
		this.responseMessage = responseMessage;
	}

	public String getValidityInSec() {
		return validityInSec;
	}

	public void setValidityInSec(String validityInSec) {
		this.validityInSec = validityInSec;
	}

	public boolean isCaptchaRequired() {
		return isCaptchaRequired;
	}

	public void setCaptchaRequired(boolean isCaptchaRequired) {
		this.isCaptchaRequired = isCaptchaRequired;
	}

	public String getResendOtpTime() {
		return resendOtpTime;
	}

	public void setResendOtpTime(String resendOtpTime) {
		this.resendOtpTime = resendOtpTime;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
	

	@Override
	public String toString() {
		return "GenerateOtpMessageResponseDTO [otpToken=" + otpToken + ", responseMessage=" + responseMessage
				+ ", validityInSec=" + validityInSec + ", resendOtpTime=" + resendOtpTime + ", isCaptchaRequired="
				+ isCaptchaRequired +", title="+title+ "]";
	}
	
}
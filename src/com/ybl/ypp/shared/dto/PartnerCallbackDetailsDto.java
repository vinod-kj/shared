package com.ybl.ypp.shared.dto;

public class PartnerCallbackDetailsDto {

	private Long partnerId;
	private String purpose;
	private String txnType;
	private String txnSubType;
	private String ownerType;
	private Long ownerId;
	private Integer maxCallbackAttempts;
	private String callbackURL;
	private String callbackRequest;
	private String customHeader;
	
	public PartnerCallbackDetailsDto() {
		
	}
	
	public PartnerCallbackDetailsDto(Long partnerId, String purpose, String txnType, String txnSubType,
			String ownerType, Long ownerId, Integer maxCallbackAttempts, String callbackURL, String callbackRequest,
			String customHeader) {
		this.partnerId = partnerId;
		this.purpose = purpose;
		this.txnType = txnType;
		this.txnSubType = txnSubType;
		this.ownerType = ownerType;
		this.ownerId = ownerId;
		this.maxCallbackAttempts = maxCallbackAttempts;
		this.callbackURL = callbackURL;
		this.callbackRequest = callbackRequest;
		this.customHeader = customHeader;
	}
	
	public Long getPartnerId() {
		return partnerId;
	}
	public void setPartnerId(Long partnerId) {
		this.partnerId = partnerId;
	}
	public String getPurpose() {
		return purpose;
	}
	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public String getTxnSubType() {
		return txnSubType;
	}
	public void setTxnSubType(String txnSubType) {
		this.txnSubType = txnSubType;
	}
	public String getOwnerType() {
		return ownerType;
	}
	public void setOwnerType(String ownerType) {
		this.ownerType = ownerType;
	}
	public Long getOwnerId() {
		return ownerId;
	}
	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
	}
	public Integer getMaxCallbackAttempts() {
		return maxCallbackAttempts;
	}
	public void setMaxCallbackAttempts(Integer maxCallbackAttempts) {
		this.maxCallbackAttempts = maxCallbackAttempts;
	}
	public String getCallbackURL() {
		return callbackURL;
	}
	public void setCallbackURL(String callbackURL) {
		this.callbackURL = callbackURL;
	}
	public String getCallbackRequest() {
		return callbackRequest;
	}
	public void setCallbackRequest(String callbackRequest) {
		this.callbackRequest = callbackRequest;
	}
	public String getCustomHeader() {
		return customHeader;
	}
	public void setCustomHeader(String customHeader) {
		this.customHeader = customHeader;
	}
	
	

}

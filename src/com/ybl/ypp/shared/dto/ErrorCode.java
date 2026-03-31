package com.ybl.ypp.shared.dto;

public class ErrorCode {
	
	private String wrapperId;
	
	private String coreApiId;
	
	private String coreApiErrorCode;
	
	private String yppErrorCode;
	
	public ErrorCode() { }

	public ErrorCode(String wrapperId, String coreApiId, String coreApiErrorCode, String yppErrorCode) {
		this.wrapperId = wrapperId;
		this.coreApiId = coreApiId;
		this.coreApiErrorCode = coreApiErrorCode;
		this.yppErrorCode = yppErrorCode;
	}

	public String getWrapperId() {
		return wrapperId;
	}
	
	public void setWrapperId(String wrapperId) {
		this.wrapperId = wrapperId;
	}
	
	public String getCoreApiId() {
		return coreApiId;
	}
	
	public void setCoreApiId(String coreApiId) {
		this.coreApiId = coreApiId;
	}
	
	public String getCoreApiErrorCode() {
		return coreApiErrorCode;
	}
	
	public void setCoreApiErrorCode(String coreApiErrorCode) {
		this.coreApiErrorCode = coreApiErrorCode;
	}
	
	public String getYppErrorCode() {
		return yppErrorCode;
	}
	
	public void setYppErrorCode(String yppErrorCode) {
		this.yppErrorCode = yppErrorCode;
	}
}

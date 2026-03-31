package com.ybl.ypp.shared.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CommonKarzaResponseDto {

    private String statusCode;
    
    private String requestId;

	private String status;

	private String error;

    private String statusMessage;
    
    private CommonKarzaResponseResultDto result;

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public CommonKarzaResponseResultDto getResult() {
		return result;
	}

	public void setResult(CommonKarzaResponseResultDto result) {
		this.result = result;
	}

	public String getStatusMessage() {
		return statusMessage;
	}

	public void setStatusMessage(String statusMessage) {
		this.statusMessage = statusMessage;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	@Override
	public String toString() {
		return "KarzaResponseDto [statusCode=" + statusCode + ", requestId=" + requestId + ", status=" + status
				+ ", error=" + error + ", statusMessage=" + statusMessage + ", result=" + result + "]";
	}
}

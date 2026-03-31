package com.ybl.ypp.shared.service.sms;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SharedSMSMessageResponse {

    private String messageId;

    private int statusCode;

    private String statusInfo;

    private String responseMessage;
    
    private int retryCount;

    public SharedSMSMessageResponse() {
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public String getStatusInfo() {
        return statusInfo;
    }

    public void setStatusInfo(String statusInfo) {
        this.statusInfo = statusInfo;
    }

	public int getRetryCount() {
		return retryCount;
	}

	public void setRetryCount(int retryCount) {
		this.retryCount = retryCount;
	}

	@Override
	public String toString() {
		return "SMSMessageResponse [messageId=" + messageId + ", statusCode=" + statusCode + ", statusInfo="
				+ statusInfo + ", responseMessage=" + responseMessage + ", retryCount=" + retryCount + "]";
	}
}

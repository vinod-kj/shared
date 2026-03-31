package com.ybl.ypp.shared.service.sms;

import com.ybl.ypp.shared.enumeration.SMSFunctionalityEnum;

public class SharedSMSMessageRequest {

    private String phoneNumber;

    private String text;
    
    private SMSFunctionalityEnum functionality;
    
    private int timeOut;
    
    private int retryCount;
    
    private long smsId;

    public SharedSMSMessageRequest() {
    }
    
    public SharedSMSMessageRequest(String phoneNumber, String text) {
        this.phoneNumber = phoneNumber;
        this.text = text;
    }

    public SharedSMSMessageRequest(String phoneNumber, String text, SMSFunctionalityEnum functinality, int timeOut, int retryCountLimit, long smsId) {
        this.phoneNumber = phoneNumber;
        this.text = text;
        this.functionality = functinality;
        this.timeOut = timeOut;
        this.retryCount =retryCountLimit;
        this.smsId = smsId;
    }

    public SharedSMSMessageRequest(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

	public SMSFunctionalityEnum getFunctionality() {
		return functionality;
	}

	public void setFunctionality(SMSFunctionalityEnum functionality) {
		this.functionality = functionality;
	}

	public int getTimeOut() {
		return timeOut;
	}

	public void setTimeOut(int timeOut) {
		this.timeOut = timeOut;
	}

	public int getRetryCount() {
		return retryCount;
	}

	public void setRetryCount(int retryCount) {
		this.retryCount = retryCount;
	}

	public long getSmsId() {
		return smsId;
	}

	public void setSmsId(long smsId) {
		this.smsId = smsId;
	}

	@Override
	public String toString() {
		return "SMSMessageRequest [phoneNumber=" + phoneNumber + ", text=" + text + ", functionality=" + functionality + ", timeOut=" + timeOut + ", retryCount=" + retryCount + ", smsId=" + smsId + "]";
	}
}

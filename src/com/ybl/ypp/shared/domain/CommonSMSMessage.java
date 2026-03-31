package com.ybl.ypp.shared.domain;

import com.ybl.ypp.domain.AbstractAuditTime;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.Instant;

/**
 * A CommonSMSMessage.
 */
@Entity
@Table(name = "sms_message")
public class CommonSMSMessage extends com.ybl.ypp.shared.domain.AbstractAuditTime implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(min = 10, max = 10)
    @Column(name = "phone_number", length = 10, nullable = false)
    private String phoneNumber;

    @Column(name = "message_id")
    private String messageId;

    @NotNull
    @Column(name = "message", nullable = false)
    private String message;

    @NotNull
    @Column(name = "message_type", nullable = false)
    private String messageType;

    @Column(name = "response_status")
    private String responseStatus;

    @Column(name = "response_status_code")
    private Integer responseStatusCode;

    @Column(name = "retry_count")
    private Integer retryCount;

    @Column(name = "delivery_status")
    private String deliveryStatus;

    @Size(max = 2000)
    @Column(name = "response_message", length = 2000)
    private String responseMessage;
    
    @Column(name ="delivery_date")
    private Instant deliveryDate;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public CommonSMSMessage phoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getMessageId() {
        return messageId;
    }

    public CommonSMSMessage messageId(String messageId) {
        this.messageId = messageId;
        return this;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getMessage() {
        return message;
    }

    public CommonSMSMessage message(String message) {
        this.message = message;
        return this;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessageType() {
        return messageType;
    }

    public CommonSMSMessage messageType(String messageType) {
        this.messageType = messageType;
        return this;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public String getResponseStatus() {
        return responseStatus;
    }

    public CommonSMSMessage responseStatus(String responseStatus) {
        this.responseStatus = responseStatus;
        return this;
    }

    public void setResponseStatus(String responseStatus) {
        this.responseStatus = responseStatus;
    }

    public Integer getResponseStatusCode() {
        return responseStatusCode;
    }

    public CommonSMSMessage responseStatusCode(Integer responseStatusCode) {
        this.responseStatusCode = responseStatusCode;
        return this;
    }

    public void setResponseStatusCode(Integer responseStatusCode) {
        this.responseStatusCode = responseStatusCode;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public CommonSMSMessage retryCount(Integer retryCount) {
        this.retryCount = retryCount;
        return this;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public CommonSMSMessage deliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
        return this;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public CommonSMSMessage responseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
        return this;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    public Instant getDeliveryDate() {
		return deliveryDate;
	}
    
    public CommonSMSMessage deliveryDate(Instant deliveryDate) {
		this.deliveryDate = deliveryDate;
		return this;
	}
    
	public void setDeliveryDate(Instant deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonSMSMessage)) {
            return false;
        }
        return id != null && id.equals(((CommonSMSMessage) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
    public String toString() {
        return "SMSMessage{" +
            "id=" + getId() +
            ", phoneNumber='" + getPhoneNumber() + "'" +
            ", messageId='" + getMessageId() + "'" +
            ", message='" + getMessage() + "'" +
            ", messageType='" + getMessageType() + "'" +
            ", responseStatus='" + getResponseStatus() + "'" +
            ", responseStatusCode=" + getResponseStatusCode() +
            ", retryCount=" + getRetryCount() +
            ", deliveryStatus='" + getDeliveryStatus() + "'" +
            ", responseMessage='" + getResponseMessage() + "'" +
            ", deliveryDate='" + getDeliveryDate() + "'" +
            "}";
    }
}

package com.ybl.ypp.shared.domain;

import com.ybl.ypp.service.util.RandomUtil;
import com.ybl.ypp.shared.enumeration.OtpMessageOwnerType;
import com.ybl.ypp.shared.enumeration.OtpMessagePurpose;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.persistence.*;
import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.Instant;

/**
 * A CommonOtpMessage.
 */
@Entity
@Table(name = "otp_message")
public class CommonOtpMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "otp_token", nullable = false)
    private String otpToken;

    @NotNull
    @Column(name = "otp_secret_key", nullable = false)
    private String otpSecretKey;

    @NotNull
    @Column(name = "created_date", nullable = false)
    private Instant createdDate;

    @NotNull
    @Size(max = 10)
    @Column(name = "mobile_number", length = 10, nullable = false)
    private String mobileNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "purpose", nullable = false)
    private OtpMessagePurpose purpose;

    @Column(name = "owner_id")
    private Long ownerId;

    @NotNull
    @Column(name = "owner_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private OtpMessageOwnerType ownerType;

    @Column(name = "otp_valid_till")
    private Instant otpValidTill;

    @Column(name = "is_verified")
    private Boolean isVerified = Boolean.FALSE;

    @Column(name = "resend_count")
    private Integer resendCount = 0;

    @NotNull
    @Column(name = "ip", nullable = false)
    private String ip;

    @Column(name = "verified_at")
    private Instant verifiedAt;

    @Column(name = "fail_count")
    private Integer failCount = 0;

    @OneToOne
    @JoinColumn(unique = true)
    private CommonSMSMessage sMSMessage;
    
    @Column(name = "partner_reference_number")
    private String partnerReferenceNumber;
    
    @Column(name = "purpose_name")
    private String purposeName;
    
    @Column(name = "agent_name")
    private String agentName;
    
    @Column(name = "link")
    private String link;

    @PrePersist
    private void setIp() {
    	if (this.id == null) {
			HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
					.getRequest();
			this.ip = RandomUtil.getClientIp(request);
		}
    }

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOtpToken() {
        return otpToken;
    }

    public CommonOtpMessage otpToken(String otpToken) {
        this.otpToken = otpToken;
        return this;
    }

    public void setOtpToken(String otpToken) {
        this.otpToken = otpToken;
    }

    public String getOtpSecretKey() {
        return otpSecretKey;
    }

    public CommonOtpMessage otpSecretKey(String otpSecretKey) {
        this.otpSecretKey = otpSecretKey;
        return this;
    }

    public void setOtpSecretKey(String otpSecretKey) {
        this.otpSecretKey = otpSecretKey;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public CommonOtpMessage createdDate(Instant createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public CommonOtpMessage mobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
        return this;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public OtpMessagePurpose getPurpose() {
        return purpose;
    }

    public CommonOtpMessage purpose(OtpMessagePurpose purpose) {
        this.purpose = purpose;
        return this;
    }

    public void setPurpose(OtpMessagePurpose purpose) {
        this.purpose = purpose;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public CommonOtpMessage ownerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public OtpMessageOwnerType getOwnerType() {
        return ownerType;
    }

    public CommonOtpMessage ownerType(OtpMessageOwnerType ownerType) {
        this.ownerType = ownerType;
        return this;
    }

    public void setOwnerType(OtpMessageOwnerType ownerType) {
        this.ownerType = ownerType;
    }

    public Instant getOtpValidTill() {
        return otpValidTill;
    }

    public CommonOtpMessage otpValidTill(Instant otpValidTill) {
        this.otpValidTill = otpValidTill;
        return this;
    }

    public void setOtpValidTill(Instant otpValidTill) {
        this.otpValidTill = otpValidTill;
    }

    public Boolean isIsVerified() {
        return isVerified;
    }

    public CommonOtpMessage isVerified(Boolean isVerified) {
        this.isVerified = isVerified;
        return this;
    }

    public void setIsVerified(Boolean isVerified) {
        this.isVerified = isVerified;
    }

    public Integer getResendCount() {
        return resendCount;
    }

    public CommonOtpMessage resendCount(Integer resendCount) {
        this.resendCount = resendCount;
        return this;
    }

    public void setResendCount(Integer resendCount) {
        this.resendCount = resendCount;
    }

    public String getIp() {
        return ip;
    }

    public CommonOtpMessage ip(String ip) {
        this.ip = ip;
        return this;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public CommonSMSMessage getSMSMessage() {
        return sMSMessage;
    }

    public CommonOtpMessage sMSMessage(CommonSMSMessage sMSMessage) {
        this.sMSMessage = sMSMessage;
        return this;
    }

    public void setSMSMessage(CommonSMSMessage sMSMessage) {
        this.sMSMessage = sMSMessage;
    }

    public Instant getVerifiedAt() {
		return verifiedAt;
	}

	public void setVerifiedAt(Instant verifiedAt) {
		this.verifiedAt = verifiedAt;
	}

	public Integer getFailCount() {
		return failCount;
	}

	public void setFailCount(Integer failCount) {
		this.failCount = failCount;
	}
	
	public String getPurposeName() {
		return purposeName;
	}

	public void setPurposeName(String purposeName) {
		this.purposeName = purposeName;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}
	
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove


	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonOtpMessage)) {
            return false;
        }
        return id != null && id.equals(((CommonOtpMessage) o).id);
    }

    public String getPartnerReferenceNumber() {
		return partnerReferenceNumber;
	}

	public void setPartnerReferenceNumber(String partnerReferenceNumber) {
		this.partnerReferenceNumber = partnerReferenceNumber;
	}

	public boolean validate(OtpMessageOwnerType ownerType, String mobileNumber, OtpMessagePurpose purpose) {
        if (this.ownerType.equals(ownerType) && this.mobileNumber.equals(mobileNumber) && this.purpose.equals(purpose) && !this.isVerified)
            return true;
        return false;
    }
    
    public boolean validate(OtpMessageOwnerType ownerType, Long ownerId, String mobileNumber, OtpMessagePurpose purpose) {
        if (this.ownerType.equals(ownerType) && this.ownerId.equals(ownerId) && this.mobileNumber.equals(mobileNumber) && this.purpose.equals(purpose) && !this.isVerified)
            return true;
        return false;
    }

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
    public String toString() {
        return "OtpMessage{" +
            "id=" + getId() +
            ", otpToken='" + getOtpToken() + "'" +
            ", otpSecretKey='" + getOtpSecretKey() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", mobileNumber='" + getMobileNumber() + "'" +
            ", purpose='" + getPurpose() + "'" +
            ", ownerId=" + getOwnerId() +
            ", ownerType='" + getOwnerType() + "'" +
            ", otpValidTill=" + getOtpValidTill() +
            ", isVerified='" + isIsVerified() + "'" +
            ", resendCount=" + getResendCount() +
            ", ip='" + getIp() + "'" +
            ", partnerReferenceNumber='" + getPartnerReferenceNumber() + "'" +
            ", purposeName=" + getPurposeName() +
            ", agentName='" + getAgentName() + "'" +
            ", link='" + getLink() + "'" +
            "}";
    }
}

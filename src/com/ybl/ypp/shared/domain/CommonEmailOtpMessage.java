package com.ybl.ypp.shared.domain;

import com.ybl.ypp.shared.enumeration.DynamicUrlOwnerTypeEnum;
import com.ybl.ypp.shared.enumeration.DynamicUrlPurposeEnum;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.Instant;

/**
 * A CommonEmailOtpMessage.
 */
@Entity
@Table(name = "email_otp_message")
public class CommonEmailOtpMessage implements Serializable {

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
    @Column(name = "email_id", nullable = false)
    private String emailId;

    @Column(name = "otp_valid_till")
    private Instant otpValidTill;

    @Column(name = "is_verified")
    private Boolean isVerified;

    @Column(name = "resend_count")
    private Integer resendCount;

    @NotNull
    @Column(name = "ip",  nullable = false)
    private String ip;

    @Column(name = "fail_count")
    private Integer failCount;

    @Column(name = "verified_at")
    private Instant verifiedAt;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "owner_type")
    private DynamicUrlOwnerTypeEnum ownerType;
    
    @Column(name = "owner_id")
    private Long ownerId;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "purpose")
    private DynamicUrlPurposeEnum purpose;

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

    public CommonEmailOtpMessage otpToken(String otpToken) {
        this.otpToken = otpToken;
        return this;
    }

    public void setOtpToken(String otpToken) {
        this.otpToken = otpToken;
    }

    public String getOtpSecretKey() {
        return otpSecretKey;
    }

    public CommonEmailOtpMessage otpSecretKey(String otpSecretKey) {
        this.otpSecretKey = otpSecretKey;
        return this;
    }

    public void setOtpSecretKey(String otpSecretKey) {
        this.otpSecretKey = otpSecretKey;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public CommonEmailOtpMessage createdDate(Instant createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getEmailId() {
        return emailId;
    }

    public CommonEmailOtpMessage emailId(String emailId) {
        this.emailId = emailId;
        return this;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public Instant getOtpValidTill() {
        return otpValidTill;
    }

    public CommonEmailOtpMessage otpValidTill(Instant otpValidTill) {
        this.otpValidTill = otpValidTill;
        return this;
    }

    public void setOtpValidTill(Instant otpValidTill) {
        this.otpValidTill = otpValidTill;
    }

    public Boolean isIsVerified() {
        return isVerified;
    }

    public CommonEmailOtpMessage isVerified(Boolean isVerified) {
        this.isVerified = isVerified;
        return this;
    }

    public void setIsVerified(Boolean isVerified) {
        this.isVerified = isVerified;
    }

    public Integer getResendCount() {
        return resendCount;
    }

    public CommonEmailOtpMessage resendCount(Integer resendCount) {
        this.resendCount = resendCount;
        return this;
    }

    public void setResendCount(Integer resendCount) {
        this.resendCount = resendCount;
    }

    public String getIp() {
        return ip;
    }

    public CommonEmailOtpMessage ip(String ip) {
        this.ip = ip;
        return this;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public Integer getFailCount() {
        return failCount;
    }

    public CommonEmailOtpMessage failCount(Integer failCount) {
        this.failCount = failCount;
        return this;
    }

    public void setFailCount(Integer failCount) {
        this.failCount = failCount;
    }

    public Instant getVerifiedAt() {
        return verifiedAt;
    }

    public CommonEmailOtpMessage verifiedAt(Instant verifiedAt) {
        this.verifiedAt = verifiedAt;
        return this;
    }

    public void setVerifiedAt(Instant verifiedAt) {
        this.verifiedAt = verifiedAt;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    public DynamicUrlOwnerTypeEnum getOwnerType() {
		return ownerType;
	}

	public void setOwnerType(DynamicUrlOwnerTypeEnum ownerType) {
		this.ownerType = ownerType;
	}

	public Long getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
	}

	public DynamicUrlPurposeEnum getPurpose() {
		return purpose;
	}

	public void setPurpose(DynamicUrlPurposeEnum purpose) {
		this.purpose = purpose;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonEmailOtpMessage)) {
            return false;
        }
        return id != null && id.equals(((CommonEmailOtpMessage) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
    public String toString() {
        return "CommonEmailOtpMessage{" +
            "id=" + getId() +
            ", otpToken='" + getOtpToken() + "'" +
            ", otpSecretKey='" + getOtpSecretKey() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", emailId='" + getEmailId() + "'" +
            ", otpValidTill='" + getOtpValidTill() + "'" +
            ", isVerified='" + isIsVerified() + "'" +
            ", resendCount=" + getResendCount() +
            ", ip='" + getIp() + "'" +
            ", failCount=" + getFailCount() +
            ", verifiedAt='" + getVerifiedAt() + "'" +
            ", ownerType='" + getOwnerType() + "'" +
            ", ownerId='" + getOwnerId() + "'" +
            ", purpose='" + getPurpose() + "'" +
            "}";
    }
}

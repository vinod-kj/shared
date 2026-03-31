package com.ybl.ypp.shared.domain;

import com.ybl.ypp.shared.enumeration.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.Instant;

/**
 * A CommonDynamicUrls.
 */
@Entity
@Table(name = "dynamic_urls")
public class CommonDynamicUrls implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "url", length = 100, nullable = false)
    private String url;

    @NotNull
    @Size(max = 32)
    @Column(name = "unique_identifier", length = 32, nullable = false)
    private String uniqueIdentifier;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "owner_type", nullable = false)
    private DynamicUrlOwnerTypeEnum ownerType;

    @NotNull
    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "purpose", nullable = false)
    private DynamicUrlPurposeEnum purpose;

    @NotNull
    @Column(name = "valid_till", nullable = false)
    private Instant validTill;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "verification_mode", nullable = false)
    private DynamicUrlVerModeEnum verificationMode;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private DynamicUrlStatusEnum status;

    @Enumerated(EnumType.STRING)
    @Column(name = "inactivation_reason")
    private DynamicUrlReasonEnum inactivationReason;

    @Column(name = "last_access_attempt_date")
    private Instant lastAccessAttemptDate;

    @Column(name = "last_access_ip")
    private String lastAccessIp;

    @Column(name = "unsuccessful_access_attempts")
    private Integer unsuccessfulAccessAttempts;

    @Column(name = "partner_id")
    private Long partnerId;
    
    @Column(name = "auth_token")
    private String authToken;
    
    @Column(name = "auth_token_valid_till")
    private Instant authTokenValidTill;

    @CreatedDate
    @Column(name = "created_date", updatable = false)

    private Instant createdDate = Instant.now();

    @LastModifiedDate
    @Column(name = "last_modified_date")

    private Instant lastModifiedDate = Instant.now();

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public CommonDynamicUrls url(String url) {
        this.url = url;
        return this;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUniqueIdentifier() {
        return uniqueIdentifier;
    }

    public CommonDynamicUrls uniqueIdentifier(String uniqueIdentifier) {
        this.uniqueIdentifier = uniqueIdentifier;
        return this;
    }

    public void setUniqueIdentifier(String uniqueIdentifier) {
        this.uniqueIdentifier = uniqueIdentifier;
    }

    public DynamicUrlOwnerTypeEnum getOwnerType() {
        return ownerType;
    }

    public CommonDynamicUrls ownerType(DynamicUrlOwnerTypeEnum ownerType) {
        this.ownerType = ownerType;
        return this;
    }

    public void setOwnerType(DynamicUrlOwnerTypeEnum ownerType) {
        this.ownerType = ownerType;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public CommonDynamicUrls ownerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public DynamicUrlPurposeEnum getPurpose() {
        return purpose;
    }

    public CommonDynamicUrls purpose(DynamicUrlPurposeEnum purpose) {
        this.purpose = purpose;
        return this;
    }

    public void setPurpose(DynamicUrlPurposeEnum purpose) {
        this.purpose = purpose;
    }

    public Instant getValidTill() {
        return validTill;
    }

    public CommonDynamicUrls validTill(Instant validTill) {
        this.validTill = validTill;
        return this;
    }

    public void setValidTill(Instant validTill) {
        this.validTill = validTill;
    }

    public DynamicUrlVerModeEnum getVerificationMode() {
        return verificationMode;
    }

    public CommonDynamicUrls verificationMode(DynamicUrlVerModeEnum verificationMode) {
        this.verificationMode = verificationMode;
        return this;
    }

    public void setVerificationMode(DynamicUrlVerModeEnum verificationMode) {
        this.verificationMode = verificationMode;
    }

    public DynamicUrlStatusEnum getStatus() {
        return status;
    }

    public CommonDynamicUrls status(DynamicUrlStatusEnum status) {
        this.status = status;
        return this;
    }

    public void setStatus(DynamicUrlStatusEnum status) {
        this.status = status;
    }

    public DynamicUrlReasonEnum getInactivationReason() {
        return inactivationReason;
    }

    public CommonDynamicUrls inactivationReason(DynamicUrlReasonEnum inactivationReason) {
        this.inactivationReason = inactivationReason;
        return this;
    }

    public void setInactivationReason(DynamicUrlReasonEnum inactivationReason) {
        this.inactivationReason = inactivationReason;
    }

    public Instant getLastAccessAttemptDate() {
        return lastAccessAttemptDate;
    }

    public CommonDynamicUrls lastAccessAttemptDate(Instant lastAccessAttemptDate) {
        this.lastAccessAttemptDate = lastAccessAttemptDate;
        return this;
    }

    public void setLastAccessAttemptDate(Instant lastAccessAttemptDate) {
        this.lastAccessAttemptDate = lastAccessAttemptDate;
    }

    public String getLastAccessIp() {
        return lastAccessIp;
    }

    public CommonDynamicUrls lastAccessIp(String lastAccessIp) {
        this.lastAccessIp = lastAccessIp;
        return this;
    }

    public void setLastAccessIp(String lastAccessIp) {
        this.lastAccessIp = lastAccessIp;
    }

    public Integer getUnsuccessfulAccessAttempts() {
        return unsuccessfulAccessAttempts;
    }

    public CommonDynamicUrls unsuccessfulAccessAttempts(Integer unsuccessfulAccessAttempts) {
        this.unsuccessfulAccessAttempts = unsuccessfulAccessAttempts;
        return this;
    }

    public CommonDynamicUrls partnerId(Long partnerId) {
        this.partnerId = partnerId;
        return this;
    }


    public void setUnsuccessfulAccessAttempts(Integer unsuccessfulAccessAttempts) {
        this.unsuccessfulAccessAttempts = unsuccessfulAccessAttempts;
    }

    public Long getPartnerId() {
        return partnerId;
    }

    public void setPartnerId(Long partnerId) {
        this.partnerId = partnerId;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    public String getAuthToken() {
		return authToken;
	}

	public void setAuthToken(String authToken) {
		this.authToken = authToken;
	}

	public Instant getAuthTokenValidTill() {
		return authTokenValidTill;
	}

	public void setAuthTokenValidTill(Instant authTokenValidTill) {
		this.authTokenValidTill = authTokenValidTill;
	}

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonDynamicUrls)) {
            return false;
        }
        return id != null && id.equals(((CommonDynamicUrls) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
    public String toString() {
        return "CommonDynamicUrls{" +
            "id=" + getId() +
            ", url='" + getUrl() + "'" +
            ", uniqueIdentifier='" + getUniqueIdentifier() + "'" +
            ", ownerType='" + getOwnerType() + "'" +
            ", ownerId=" + getOwnerId() +
            ", purpose='" + getPurpose() + "'" +
            ", validTill='" + getValidTill() + "'" +
            ", verificationMode='" + getVerificationMode() + "'" +
            ", status='" + getStatus() + "'" +
            ", inactivationReason='" + getInactivationReason() + "'" +
            ", lastAccessAttemptDate='" + getLastAccessAttemptDate() + "'" +
            ", lastAccessIp='" + getLastAccessIp() + "'" +
            ", unsuccessfulAccessAttempts=" + getUnsuccessfulAccessAttempts() +
            ", authToken=" + getAuthToken() +
            ", authTokenValidTill=" + getAuthTokenValidTill() +
            "}";
    }
}

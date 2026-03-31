package com.ybl.ypp.shared.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ybl.ypp.domain.AbstractAuditingEntity;
import com.ybl.ypp.shared.enumeration.CommunicationModeEnum;
import com.ybl.ypp.shared.enumeration.OwnerTypeEnum;
import com.ybl.ypp.shared.enumeration.Status;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;

/**
 * A CommonYPHubUser.
 */
@Entity
@Table(name = "yphub_user")

public class CommonYPHubUser extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "owner_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private OwnerTypeEnum ownerType;

    @NotNull
    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @NotNull
    @Column(name = "user_name", nullable = false, unique = true)
    private String userName;

    @NotNull
    @Column(name = "password", nullable = false)
    private String password;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "reset_key")
    @JsonIgnore
    private String resetKey;

    @Column(name = "reset_date")
    private Instant resetDate = null;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "is_login_access_locked")
    private boolean isLoginAccessLocked;

    @Column(name = "last_locked_at")
    private Instant lastLockedAt;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "communication_mode", nullable = false)
    private CommunicationModeEnum communicationMode;

    @Column(name = "last_password_set_at")
    private Instant lastPasswordSetAt;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OwnerTypeEnum getOwnerType() {
        return ownerType;
    }

    public CommonYPHubUser ownerType(OwnerTypeEnum ownerType) {
        this.ownerType = ownerType;
        return this;
    }

    public void setOwnerType(OwnerTypeEnum ownerType) {
        this.ownerType = ownerType;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public CommonYPHubUser ownerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public String getUserName() {
        return userName;
    }

    public CommonYPHubUser userName(String userName) {
        this.userName = userName;
        return this;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public CommonYPHubUser password(String password) {
        this.password = password;
        return this;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public CommonYPHubUser name(String name) {
        this.name = name;
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getResetKey() {
		return resetKey;
	}

	public void setResetKey(String resetKey) {
		this.resetKey = resetKey;
	}

	public Instant getResetDate() {
		return resetDate;
	}

	public void setResetDate(Instant resetDate) {
		this.resetDate = resetDate;
	}

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here
	public Status getStatus() {
		return status;
	}

    public CommonYPHubUser status(Status status) {
        this.status = status;
        return this;
    }

	public void setStatus(Status status) {
		this.status = status;
	}

    public boolean isLoginAccessLocked() {
  		return isLoginAccessLocked;
  	}

  	public void setLoginAccessLocked(boolean isLoginAccessLocked) {
  		this.isLoginAccessLocked = isLoginAccessLocked;
  	}

  	public Instant getLastLockedAt() {
  		return lastLockedAt;
  	}

  	public void setLastLockedAt(Instant lastLockedAt) {
  		this.lastLockedAt = lastLockedAt;
  	}

	public CommunicationModeEnum getCommunicationMode() {
		return communicationMode;
	}

	public CommonYPHubUser communicationMode(CommunicationModeEnum communicationMode) {
		this.communicationMode = communicationMode;
		return this;
	}

	public void setCommunicationMode(CommunicationModeEnum communicationMode) {
		this.communicationMode = communicationMode;
	}

	public Instant getLastPasswordSetAt() {
		return lastPasswordSetAt;
	}

	public void setLastPasswordSetAt(Instant lastPasswordSetAt) {
		this.lastPasswordSetAt = lastPasswordSetAt;
	}

	public CommonYPHubUser lastPasswordSetAt(Instant lastPasswordSetAt) {
		this.lastPasswordSetAt = lastPasswordSetAt;
		return this;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonYPHubUser)) {
            return false;
        }
        return id != null && id.equals(((CommonYPHubUser) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

	@Override
	public String toString() {
		return "CommonYPHubUser [id=" + id + ", ownerType=" + ownerType + ", ownerId=" + ownerId + ", userName=" + userName
				+ ", password=" + password + ", name=" + name + ", resetKey=" + resetKey + ", resetDate=" + resetDate
				+ ", status=" + status + ", isLoginAccessLocked=" + isLoginAccessLocked + ", lastLockedAt="
				+ lastLockedAt +", communicationMode='" + getCommunicationMode() + "'" + "]";
	}


}

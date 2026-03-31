package com.ybl.ypp.shared.domain;
import com.ybl.ypp.domain.AbstractAuditTime;
import com.ybl.ypp.domain.YpHubProgram;
import shared.enumeration.ErrorTypeEnum;

import java.io.Serializable;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;


/**
 * A ErrorCodeMessageMaster.
 */
@Entity
@Table(name = "error_code_message_master")
public class ErrorCodeMessageMaster extends AbstractAuditTime implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "wrapper_id", nullable = false)
    private String wrapperId;

    @NotNull
    @Column(name = "core_api_id", nullable = false)
    private String coreApiId;

    @Column(name = "core_api_error_code")
    private String coreApiErrorCode;

    @Column(name = "core_api_error_message")
    private String coreApiErrorMessage;

    @Column(name = "ypp_error_code")
    private String yppErrorCode;

    @Column(name = "ypp_error_message")
    private String yppErrorMessage;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "error_type")
    private ErrorTypeEnum errorType;
    
    @ManyToOne
    private YpHubProgram ypHubProgram;
    
    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWrapperId() {
        return wrapperId;
    }

    public ErrorCodeMessageMaster wrapperId(String wrapperId) {
        this.wrapperId = wrapperId;
        return this;
    }

    public void setWrapperId(String wrapperId) {
        this.wrapperId = wrapperId;
    }

    public String getCoreApiId() {
        return coreApiId;
    }

    public ErrorCodeMessageMaster coreApiId(String coreApiId) {
        this.coreApiId = coreApiId;
        return this;
    }

    public void setCoreApiId(String coreApiId) {
        this.coreApiId = coreApiId;
    }

    public String getCoreApiErrorCode() {
        return coreApiErrorCode;
    }

    public ErrorCodeMessageMaster coreApiErrorCode(String coreApiErrorCode) {
        this.coreApiErrorCode = coreApiErrorCode;
        return this;
    }

    public void setCoreApiErrorCode(String coreApiErrorCode) {
        this.coreApiErrorCode = coreApiErrorCode;
    }

    public String getCoreApiErrorMessage() {
        return coreApiErrorMessage;
    }

    public ErrorCodeMessageMaster coreApiErrorMessage(String coreApiErrorMessage) {
        this.coreApiErrorMessage = coreApiErrorMessage;
        return this;
    }

    public void setCoreApiErrorMessage(String coreApiErrorMessage) {
        this.coreApiErrorMessage = coreApiErrorMessage;
    }

    public String getYppErrorCode() {
        return yppErrorCode;
    }

    public ErrorCodeMessageMaster yppErrorCode(String yppErrorCode) {
        this.yppErrorCode = yppErrorCode;
        return this;
    }

    public void setYppErrorCode(String yppErrorCode) {
        this.yppErrorCode = yppErrorCode;
    }

    public String getYppErrorMessage() {
        return yppErrorMessage;
    }

    public ErrorCodeMessageMaster yppErrorMessage(String yppErrorMessage) {
        this.yppErrorMessage = yppErrorMessage;
        return this;
    }

    public void setYppErrorMessage(String yppErrorMessage) {
        this.yppErrorMessage = yppErrorMessage;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    public ErrorTypeEnum getErrorType() {
        return errorType;
    }

    public void setErrorType(ErrorTypeEnum errorType) {
        this.errorType = errorType;
    }

    public ErrorCodeMessageMaster errorType(ErrorTypeEnum errorType) {
        this.errorType = errorType;
        return this;
    }
    
    
	public YpHubProgram getYpHubProgram() {
		return ypHubProgram;
	}

	public void setYpHubProgram(YpHubProgram ypHubProgram) {
		this.ypHubProgram = ypHubProgram;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ErrorCodeMessageMaster)) {
            return false;
        }
        return id != null && id.equals(((ErrorCodeMessageMaster) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
    public String toString() {
        return "ErrorCodeMessageMaster{" +
            "id=" + getId() +
            ", wrapperId='" + getWrapperId() + "'" +
            ", coreApiId='" + getCoreApiId() + "'" +
            ", coreApiErrorCode='" + getCoreApiErrorCode() + "'" +
            ", coreApiErrorMessage='" + getCoreApiErrorMessage() + "'" +
            ", yppErrorCode='" + getYppErrorCode() + "'" +
            ", yppErrorMessage='" + getYppErrorMessage() + "'" +
            ", errorType='" + getErrorType() + "'" +
            ", ypHubProgram='" + getYpHubProgram() + "'" +
            "}";
    }
}

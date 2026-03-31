package com.ybl.ypp.shared.dto;
import java.io.Serializable;
import java.util.Objects;

import com.ybl.ypp.domain.YpHubProgram;
import com.ybl.ypp.shared.domain.AbstractAuditTime;

import io.github.jhipster.service.filter.LongFilter;
import com.ybl.ypp.shared.domain.ErrorCodeMessageMaster;

import shared.enumeration.ErrorTypeEnum;

/**
 * A DTO for the {@link com.ybl.ypp.domain.ErrorCodeMessageMaster} entity.
 */
public class ErrorCodeMessageMasterDTO extends AbstractAuditTime implements Serializable {

    private Long id;

    private String wrapperId;

    private String coreApiId;

    private String coreApiErrorCode;

    private String coreApiErrorMessage;

    private String yppErrorCode;

    private String yppErrorMessage;

    private ErrorTypeEnum errorType;
    
    private YpHubProgram ypHubProgram;
    
    private Long ypHubProgramId;
    
    private String ypHubProgramName;
    
    public ErrorCodeMessageMasterDTO() {
    	
	}

	public ErrorCodeMessageMasterDTO(ErrorCodeMessageMaster errorCodeMessageMaster) {
		this.id = errorCodeMessageMaster.getId();
		this.wrapperId = errorCodeMessageMaster.getWrapperId();
		this.coreApiId = errorCodeMessageMaster.getCoreApiId();
		this.coreApiErrorCode = errorCodeMessageMaster.getCoreApiErrorCode();
		this.coreApiErrorMessage = errorCodeMessageMaster.getCoreApiErrorMessage();
		this.yppErrorCode = errorCodeMessageMaster.getYppErrorCode();
		this.yppErrorMessage = errorCodeMessageMaster.getYppErrorMessage();
		this.setCreatedDate(errorCodeMessageMaster.getCreatedDate());
		this.setLastModifiedDate(errorCodeMessageMaster.getLastModifiedDate());
		this.errorType = errorCodeMessageMaster.getErrorType();
		if(null != errorCodeMessageMaster.getYpHubProgram()) {
			this.ypHubProgramId=errorCodeMessageMaster.getYpHubProgram().getId();
			this.ypHubProgramName=errorCodeMessageMaster.getYpHubProgram().getName();
		}
	}

	public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getCoreApiErrorMessage() {
        return coreApiErrorMessage;
    }

    public void setCoreApiErrorMessage(String coreApiErrorMessage) {
        this.coreApiErrorMessage = coreApiErrorMessage;
    }

    public String getYppErrorCode() {
        return yppErrorCode;
    }

    public void setYppErrorCode(String yppErrorCode) {
        this.yppErrorCode = yppErrorCode;
    }

    public String getYppErrorMessage() {
        return yppErrorMessage;
    }

    public void setYppErrorMessage(String yppErrorMessage) {
        this.yppErrorMessage = yppErrorMessage;
    }

    public ErrorTypeEnum getErrorType() {
        return errorType;
    }

    public void setErrorType(ErrorTypeEnum errorType) {
        this.errorType = errorType;
    }
    
    public YpHubProgram getYpHubProgram() {
		return ypHubProgram;
	}

	public void setYpHubProgram(YpHubProgram ypHubProgram) {
		this.ypHubProgram = ypHubProgram;
	}

	public Long getYpHubProgramId() {
		return ypHubProgramId;
	}

	public void setYpHubProgramId(Long ypHubProgramId) {
		this.ypHubProgramId = ypHubProgramId;
	}
	
	public String getYpHubProgramName() {
		return ypHubProgramName;
	}

	public void setYpHubProgramName(String ypHubProgramName) {
		this.ypHubProgramName = ypHubProgramName;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ErrorCodeMessageMasterDTO errorCodeMessageMasterDTO = (ErrorCodeMessageMasterDTO) o;
        if (errorCodeMessageMasterDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), errorCodeMessageMasterDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "ErrorCodeMessageMasterDTO{" +
            "id=" + getId() +
            ", wrapperId='" + getWrapperId() + "'" +
            ", coreApiId='" + getCoreApiId() + "'" +
            ", coreApiErrorCode='" + getCoreApiErrorCode() + "'" +
            ", coreApiErrorMessage='" + getCoreApiErrorMessage() + "'" +
            ", yppErrorCode='" + getYppErrorCode() + "'" +
            ", yppErrorMessage='" + getYppErrorMessage() + "'" +
            ", errorType='" + getErrorType() + "'" +
            ", ypHubProgram='" + getYpHubProgram() + "'" +
            ", ypHubProgramId ='" + getYpHubProgramId() + "'" +
            ", ypHubProgramName ='" + getYpHubProgramName() + "'" +
            "}";
    }
}

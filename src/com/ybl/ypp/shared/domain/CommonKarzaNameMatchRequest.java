package com.ybl.ypp.shared.domain;

import javax.persistence.*;
import javax.validation.constraints.*;

import java.io.Serializable;
import java.math.BigDecimal;

import com.ybl.ypp.shared.enumeration.OwnerTypeEnum;

/**
 * A KarzaNameMatchRequest.
 */
@Entity
@Table(name = "karza_name_match_request")
public class CommonKarzaNameMatchRequest extends AbstractAuditTime implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "owner_type", nullable = false)
    private OwnerTypeEnum ownerType;

    @Column(name = "owner_id")
    private Long ownerId;

    @NotNull
    @Column(name = "name1", nullable = false)
    private String name1;

    @NotNull
    @Column(name = "name2", nullable = false)
    private String name2;

    @Column(name = "status_code")
    private Integer statusCode;

    @Column(name = "request_id")
    private String requestId;

    @Column(name = "score", precision = 21, scale = 2)
    private BigDecimal score;

    @Column(name = "result")
    private Boolean result;
    
    @Lob
    @Column(name = "response_data")
    private String responseData;

    @Column(name = "partner_id")
    private Long partnerId;
    
    @Column(name = "entity_type")
    private String entityType;
    
    @Column(name = "concat_names")
    private String concatNames;


    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OwnerTypeEnum getOwnerType() {
        return ownerType;
    }

    public CommonKarzaNameMatchRequest ownerType(OwnerTypeEnum ownerType) {
        this.ownerType = ownerType;
        return this;
    }

    public void setOwnerType(OwnerTypeEnum ownerType) {
        this.ownerType = ownerType;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public CommonKarzaNameMatchRequest ownerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public String getName1() {
        return name1;
    }

    public CommonKarzaNameMatchRequest name1(String name1) {
        this.name1 = name1;
        return this;
    }

    public void setName1(String name1) {
        this.name1 = name1;
    }

    public String getName2() {
        return name2;
    }

    public CommonKarzaNameMatchRequest name2(String name2) {
        this.name2 = name2;
        return this;
    }

    public void setName2(String name2) {
        this.name2 = name2;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public CommonKarzaNameMatchRequest statusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public String getRequestId() {
        return requestId;
    }

    public CommonKarzaNameMatchRequest requestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public BigDecimal getScore() {
        return score;
    }

    public CommonKarzaNameMatchRequest score(BigDecimal score) {
        this.score = score;
        return this;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public Boolean isResult() {
        return result;
    }

    public CommonKarzaNameMatchRequest result(Boolean result) {
        this.result = result;
        return this;
    }

    public void setResult(Boolean result) {
        this.result = result;
    }

    public Long getPartnerId() {
        return partnerId;
    }

    public CommonKarzaNameMatchRequest partnerId(Long partnerId) {
        this.partnerId = partnerId;
        return this;
    }

    public void setPartnerId(Long partnerId) {
        this.partnerId = partnerId;
    }
    
    public String getResponseData() {
        return responseData;
    }

    public CommonKarzaNameMatchRequest responseData(String responseData) {
        this.responseData = responseData;
        return this;
    }

    public void setResponseData(String responseData) {
        this.responseData = responseData;
    }
    
    public String getEntityType() {
		return entityType;
	}
    
    public CommonKarzaNameMatchRequest entityType(String entityType) {
        this.entityType = entityType;
        return this;
    }

	public void setEntityType(String entityType) {
		this.entityType = entityType;
	}
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    public String getConcatNames() {
		return concatNames;
	}

	public void setConcatNames(String concatNames) {
		this.concatNames = concatNames;
	}



    @Override
    public String toString() {
        return "KarzaNameMatchRequest{" +
            "id=" + getId() +
            ", ownerType='" + getOwnerType() + "'" +
            ", ownerId=" + getOwnerId() +
            ", name1='" + getName1() + "'" +
            ", name2='" + getName2() + "'" +
            ", statusCode=" + getStatusCode() +
            ", requestId='" + getRequestId() + "'" +
            ", score=" + getScore() +
            ", entityType='" + getEntityType() + "'" +
            ", concatNames='" + getConcatNames() + "'" +
            ", result='" + isResult() + "'" +
            "}";
    }
}

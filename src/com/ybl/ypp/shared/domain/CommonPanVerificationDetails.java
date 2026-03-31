package com.ybl.ypp.shared.domain;

import com.ybl.ypp.domain.AbstractAuditTime;
import com.ybl.ypp.shared.enumeration.KycOwnerType;
import com.ybl.ypp.shared.enumeration.SalutationEnum;

import javax.persistence.*;
import java.io.Serializable;

/**
 * A CommonPanVerificationDetails.
 */
@Entity
@Table(name = "pan_verification_details")

public class CommonPanVerificationDetails extends AbstractAuditTime implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pan_no")
    private String panNo;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "gender")
    private String gender;

    @Column(name = "dob")
    private String dob;

    @Column(name = "issue_date")
    private String issueDate;

    @Column(name = "pan_type")
    private String panType;

    @Column(name = "pan_data")
    private String panData;

    @Enumerated(EnumType.STRING)
    @Column(name = "owner_type")
    private KycOwnerType ownerType;

    @Column(name = "owner_id")
    private Long ownerId;
    
    @Column(name = "pan_display_name")
    private String panDisplayName;
    
    @Column(name = "transaction_id")
    private String transactionId;
    
    @Column(name = "service_name")
    private String seviceName;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "salutation")
    private SalutationEnum salutation;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPanNo() {
        return panNo;
    }

    public CommonPanVerificationDetails panNo(String panNo) {
        this.panNo = panNo;
        return this;
    }

    public void setPanNo(String panNo) {
        this.panNo = panNo;
    }

    public String getFirstName() {
        return firstName;
    }

    public CommonPanVerificationDetails firstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public CommonPanVerificationDetails middleName(String middleName) {
        this.middleName = middleName;
        return this;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public CommonPanVerificationDetails lastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public CommonPanVerificationDetails gender(String gender) {
        this.gender = gender;
        return this;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDob() {
        return dob;
    }

    public CommonPanVerificationDetails dob(String dob) {
        this.dob = dob;
        return this;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public CommonPanVerificationDetails issueDate(String issueDate) {
        this.issueDate = issueDate;
        return this;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getPanType() {
        return panType;
    }

    public CommonPanVerificationDetails panType(String panType) {
        this.panType = panType;
        return this;
    }

    public void setPanType(String panType) {
        this.panType = panType;
    }

    public String getPanData() {
        return panData;
    }

    public CommonPanVerificationDetails panData(String panData) {
        this.panData = panData;
        return this;
    }

    public void setPanData(String panData) {
        this.panData = panData;
    }

    public KycOwnerType getOwnerType() {
        return ownerType;
    }

    public CommonPanVerificationDetails ownerType(KycOwnerType ownerType) {
        this.ownerType = ownerType;
        return this;
    }

    public void setOwnerType(KycOwnerType ownerType) {
        this.ownerType = ownerType;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public CommonPanVerificationDetails ownerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }
    
    public String getPanDisplayName() {
  		return panDisplayName;
  	}

  	public void setPanDisplayName(String panDisplayName) {
  		this.panDisplayName = panDisplayName;
  	}
    
  	public CommonPanVerificationDetails panDisplayName(String panDisplayName) {
        this.panDisplayName = panDisplayName;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getSeviceName() {
		return seviceName;
	}

	public void setSeviceName(String seviceName) {
		this.seviceName = seviceName;
	}

	public SalutationEnum getSalutation() {
		return salutation;
	}

	public void setSalutation(SalutationEnum salutation) {
		this.salutation = salutation;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommonPanVerificationDetails)) {
            return false;
        }
        return id != null && id.equals(((CommonPanVerificationDetails) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
    public String toString() {
        return "CommonPanVerificationDetails{" +
            "id=" + getId() +
            ", panNo='" + getPanNo() + "'" +
            ", firstName='" + getFirstName() + "'" +
            ", middleName='" + getMiddleName() + "'" +
            ", lastName='" + getLastName() + "'" +
            ", gender='" + getGender() + "'" +
            ", dob='" + getDob() + "'" +
            ", issueDate='" + getIssueDate() + "'" +
            ", panType='" + getPanType() + "'" +
            ", panData='" + getPanData() + "'" +
            ", ownerType='" + getOwnerType() + "'" +
            ", ownerId=" + getOwnerId() +
            ", seviceName=" + getSeviceName() +
            ", transactionId=" + getTransactionId() +
            ", salutation=" + getSalutation() +
            "}";
    }
}

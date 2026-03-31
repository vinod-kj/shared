package com.ybl.ypp.shared.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PanCardDataDto {

    private String exist;
    private String firstname;
    @JsonProperty("Optiona2")
    private String optiona2;
    @JsonProperty("Optiona3")
    private String optiona3;
    private String nameOnCard;
    private String panNo;
    private String middlename;
    private String id;
    @JsonProperty("ErrorCode")
    private String ErrorCode;
    private String title;
    private String issueDate;
    private String lastname;
    @JsonProperty("ErrorDesc")
    private String errorDesc;

    public String getExist() {
        return exist;
    }

    public void setExist(String exist) {
        this.exist = exist;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getOptiona2() {
        return optiona2;
    }

    public void setOptiona2(String optiona2) {
        optiona2 = optiona2;
    }

    public String getOptiona3() {
        return optiona2;
    }

    public void setOptiona3(String optiona3) {
        optiona2 = optiona3;
    }

    public String getNameOnCard() {
        return nameOnCard;
    }

    public void setNameOnCard(String nameOnCard) {
        this.nameOnCard = nameOnCard;
    }

    public String getPanNo() {
        return panNo;
    }

    public void setPanNo(String panNo) {
        this.panNo = panNo;
    }

    public String getMiddlename() {
        return middlename;
    }

    public void setMiddlename(String middlename) {
        this.middlename = middlename;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }


    public String getErrorCode() {
		return ErrorCode;
	}

	public void setErrorCode(String errorCode) {
		ErrorCode = errorCode;
	}

	public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getErrorDesc() {
        return errorDesc;
    }

    public void setErrorDesc(String errorDesc) {
        this.errorDesc = errorDesc;
    }

    @Override
    public String toString() {
        return "PanCardDataDto{" +
            "exist='" + exist + '\'' +
            ", firstname='" + firstname + '\'' +
            ", optiona2='" + optiona2 + '\'' +
            ", optiona3='" + optiona3 + '\'' +
            ", nameOnCard='" + nameOnCard + '\'' +
            ", panNo='" + panNo + '\'' +
            ", middlename='" + middlename + '\'' +
            ", id='" + id + '\'' +
            ", ErrorCode='" + ErrorCode + '\'' +
            ", title='" + title + '\'' +
            ", issueDate='" + issueDate + '\'' +
            ", lastname='" + lastname + '\'' +
            ", errorDesc='" + errorDesc + '\'' +
            '}';
    }
}

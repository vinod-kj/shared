package com.ybl.ypp.shared.dto;

import org.apache.commons.lang3.StringUtils;
import com.ybl.ypp.shared.dto.BeneficiaryDetails;
import com.ybl.ypp.shared.dto.RemitterDetails;

public class PoboTransactionDetailsDto {

	private String clientID;
	private String partnerID;
	private String YBLReferenceNumber;
	private String partnerName;
	private String clientName;
	private String transactionType;
	private String poolName;
	private String partnerRefNumber;
	private String merchantRefNumber;
	private String transactionAmount;
	private BeneficiaryDetails beneficiaryDetails;
	private RemitterDetails remitterDetails;
	private String purpose;
	private String transactionDate;
	private String settlementStatus;

	public String getClientID() {
		return StringUtils.defaultString(clientID);
	}

	public void setClientID(String clientID) {
		this.clientID = clientID;
	}

	public String getPartnerID() {
		return StringUtils.defaultString(partnerID);
	}

	public void setPartnerID(String partnerID) {
		this.partnerID = partnerID;
	}

	public String getYBLReferenceNumber() {
		return StringUtils.defaultString(YBLReferenceNumber);
	}

	public void setYBLReferenceNumber(String yBLReferenceNumber) {
		YBLReferenceNumber = yBLReferenceNumber;
	}

	public String getPartnerName() {
		return StringUtils.defaultString(partnerName);
	}

	public void setPartnerName(String partnerName) {
		this.partnerName = partnerName;
	}

	public String getClientName() {
		return StringUtils.defaultString(clientName);
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public String getTransactionType() {
		return StringUtils.defaultString(transactionType);
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public String getPoolName() {
		return StringUtils.defaultString(poolName);
	}

	public void setPoolName(String poolName) {
		this.poolName = poolName;
	}

	public String getPartnerRefNumber() {
		return StringUtils.defaultString(partnerRefNumber);
	}

	public void setPartnerRefNumber(String partnerRefNumber) {
		this.partnerRefNumber = partnerRefNumber;
	}

	public String getMerchantRefNumber() {
		return StringUtils.defaultString(merchantRefNumber);
	}

	public void setMerchantRefNumber(String merchantRefNumber) {
		this.merchantRefNumber = merchantRefNumber;
	}

	public String getTransactionAmount() {
		return StringUtils.defaultString(transactionAmount);
	}

	public void setTransactionAmount(String transactionAmount) {
		this.transactionAmount = transactionAmount;
	}

	public BeneficiaryDetails getBeneficiaryDetails() {
		return beneficiaryDetails;
	}

	public void setBeneficiaryDetails(BeneficiaryDetails beneficiaryDetails) {
		this.beneficiaryDetails = beneficiaryDetails;
	}

	public RemitterDetails getRemitterDetails() {
		return remitterDetails;
	}

	public void setRemitterDetails(RemitterDetails remitterDetails) {
		this.remitterDetails = remitterDetails;
	}

	public String getPurpose() {
		return StringUtils.defaultString(purpose);
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getTransactionDate() {
		return StringUtils.defaultString(transactionDate);
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getSettlementStatus() {
		return StringUtils.defaultString(settlementStatus);
	}

	public void setSettlementStatus(String settlementStatus) {
		this.settlementStatus = settlementStatus;
	}

	@Override
	public String toString() {
		return "PoboTransactionDetailsDto [clientID=" + clientID + ", partnerID=" + partnerID + ", YBLReferenceNumber="
				+ YBLReferenceNumber + ", partnerName=" + partnerName + ", clientName=" + clientName
				+ ", transactionType=" + transactionType + ", poolName=" + poolName + ", partnerRefNumber="
				+ partnerRefNumber + ", merchantRefNumber=" + merchantRefNumber + ", transactionAmount="
				+ transactionAmount + ", beneficiaryDetails=" + beneficiaryDetails + ", remitterDetails="
				+ remitterDetails + ", purpose=" + purpose + ", transactionDate="
				+ transactionDate + ", settlementStatus=" + settlementStatus + "]";
	}

}

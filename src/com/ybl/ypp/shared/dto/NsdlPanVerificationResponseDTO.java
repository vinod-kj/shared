package com.ybl.ypp.shared.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
 import java.util.ArrayList;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NsdlPanVerificationResponseDTO {
	
	@JsonProperty("Transaction_ID")
	private String transactionId;
	
	@JsonProperty("Requestor_ID")
    private String requestorId;
	
	@JsonProperty("Records_count")
    private String recordsCount;
	
	@JsonProperty("response_Code")
    private String responseCode;
	
	@JsonProperty("outputData")
    private ArrayList<NsdlPanVerificationOutputData>  outputData;
	
	public NsdlPanVerificationResponseDTO() {}

	public NsdlPanVerificationResponseDTO(String transactionId, String requestorId, String recordsCount,
			String responseCode, ArrayList<NsdlPanVerificationOutputData> outputData) {
		super();
		this.transactionId = transactionId;
		this.requestorId = requestorId;
		this.recordsCount = recordsCount;
		this.responseCode = responseCode;
		this.outputData = outputData;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getRequestorId() {
		return requestorId;
	}

	public void setRequestorId(String requestorId) {
		this.requestorId = requestorId;
	}

	public String getRecordsCount() {
		return recordsCount;
	}

	public void setRecordsCount(String recordsCount) {
		this.recordsCount = recordsCount;
	}

	public String getResponseCode() {
		return responseCode;
	}

	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}


	public ArrayList<NsdlPanVerificationOutputData> getOutputData() {
		return outputData;
	}

	public void setOutputData(ArrayList<NsdlPanVerificationOutputData> outputData) {
		this.outputData = outputData;
	}

	@Override
	public String toString() {
		return "NsdlPanVerificationResponseDTO [transactionId=" + transactionId + ", requestorId=" + requestorId
				+ ", recordsCount=" + recordsCount + ", responseCode=" + responseCode + ", outputData=" + outputData
				+ "]";
	}
	

}

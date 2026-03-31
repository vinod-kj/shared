package com.ybl.ypp.shared.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
 import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NsdlPanVerificationRequestDTO {
	
	private String Transaction_ID;
	
    private String Requestor_ID;
	
    private String Records_count;
	
    private List<NsdlPanVerificationRequestInputDataDTO>  inputData;
	
	public NsdlPanVerificationRequestDTO(String transaction_ID, String requestor_ID, String records_count, List<NsdlPanVerificationRequestInputDataDTO> inputData) {
		this.Transaction_ID = transaction_ID;
		this.Requestor_ID = requestor_ID;
		this.Records_count = records_count;
		this.inputData = inputData;
	}

	@JsonProperty("Transaction_ID")
	public String getTransaction_ID() {
		return Transaction_ID;
	}

	public void setTransaction_ID(String transaction_ID) {
		Transaction_ID = transaction_ID;
	}

	@JsonProperty("Requestor_ID")
	public String getRequestor_ID() {
		return Requestor_ID;
	}

	public void setRequestor_ID(String requestor_ID) {
		Requestor_ID = requestor_ID;
	}

	@JsonProperty("Records_count")
	public String getRecords_count() {
		return Records_count;
	}

	public void setRecords_count(String records_count) {
		Records_count = records_count;
	}

	public List<NsdlPanVerificationRequestInputDataDTO> getInputData() {
		return inputData;
	}

	public void setInputData(List<NsdlPanVerificationRequestInputDataDTO> inputData) {
		this.inputData = inputData;
	}

	@Override
	public String toString() {
		return "NsdlPanVerificationRequestDTO [Transaction_ID=" + Transaction_ID + ", Requestor_ID=" + Requestor_ID
				+ ", Records_count=" + Records_count + ", inputData=" + inputData + "]";
	}

}

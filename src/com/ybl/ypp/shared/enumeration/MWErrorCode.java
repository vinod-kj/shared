package com.ybl.ypp.shared.enumeration;

public enum MWErrorCode {

	SUCCESS("SUCCESS","00", "SUCCESS"),
	PENDING("PENDING","01", "PENDING"),
	FAILURE("FAILURE","02", "FAILURE"),
	AMOUNT_GREATER_THAN_2LAKH("FAILURE","4", "Amount is greater than 2 Lakh"),
	INVALID_TRANSACTION("FAILURE","12", "Invalid transaction"),
	INVALID_AMOUNT_FIELD("FAILURE", "13", "Invalid Amount field"),
	INVALID_RESPONSE_CODE("FAILURE", "20", "Invalid response code"),
	NO_ACTION_TAKEN("FAILURE", "21", "No action taken"),
	INSUFFICIENT_BALANCE_POOL_ACCOUNT("FAILURE", "51", "Insufficient balance in pool account"),
	TRANSACTION_NOT_PERMITTED_TO_ACCOUNT("FAILURE", "57", "Transaction not permitted to account"),
	NPCI_TIME_OUT_TRANSACTION("FAILURE", "91", "NPCI time out transaction"),
	INVALID_NBIN_NO("FAILURE", "92", "Invalid NBIN no"),
	DUPLICATE_TRANSACTION("FAILURE", "94", "Duplicate transaction"),
	UNABLE_TO_PROCESS("FAILURE", "96", "Unable to process"),
	ACQUIRING_BANK_HAS_NOT_YET_IMPLEMENT_P2A_TRANSACTION("FAILURE", "MP", "Acquiring bank has not yet implement P2A transaction"),
	ACQUIRING_BANK_HAS_NOT_YET_IMPLEMENT_P2U_TRANSACTION("FAILURE", "MV", "Acquiring bank has not yet implement P2U transaction"),
	ACQUIRING_BANK_HAS_NOT_YET_IMPLEMENT_P2M_TRANSACTION("FAILURE", "MC", "Acquiring bank has not yet implement P2M transaction"),
	ACQUIRING_BANK_DECLINES_THE_TRANSACTION_DUE_TO_SOME_ERROR("FAILURE", "MA", "Acquiring bank declines the transaction, due to some error"),
	FUNCTIONALITY_NOT_YET_AVAILABLE_FOR_CUSTOMER_THROUGH_THE_ISSUING_BANK("FAILURE", "MG", "Functionality not yet available for customer through the issuing bank"),
	TRANSACTION_NOT_ALLOWED_AS_GENERAL_ERROR("FAILURE", "MT", "Transaction not allowed as general error"),
	BENEFICIARY_BANK_NOT_ENABLE_FIR("FAILURE", "MN", "Beneficiary bank not enable FIR"),
	AADHAR_CARD_NOT_PRESENT_IN_NPCI("FAILURE", "MU", "Aadhar card not present in NPCI"),
	VERIFICATION_SUCCESSFUL_BUT_ORIGINAL_CREDIT_TRANSACTION_DECLINED("FAILURE", "M0", "Verification successful but original credit transaction declined"),
	INVALID_BENEFICIARY_ACCOUNT("FAILURE", "M1", "Invalid beneficiary account"),
	DAILY_ALLOWED_AMOUNT_LIMIT_FOR_THE_BENEFICIARY_IS_EXCEEDED("FAILURE", "M2", "Daily allowed amount limit for the beneficiary is exceeded"),
	BENEFICIARY_ACCOUNT_IS_FROZEN("FAILURE", "M3", "Beneficiary account is frozen"),
	BENEFICIARY_ACCOUNT_IS_NRE_ACCOUNT("FAILURE", "M4", "Beneficiary account is NRE account"),
	BENEFICIARY_ACCOUNT_IS_CLOSED("FAILURE", "M5", "Beneficiary account is closed"),
	WHEN_THE_LIMIT_SET_FOR_THE_MEMBER_BANK_AS_PER_SETTLEMENT_GUARANTEE_FUND_HAS_BEEN_EXCEEDED("FAILURE", "M6", "When the limit set for the member bank as per Settlement guarantee fund has been exceeded"),
	HASHKEY_DOES_NOT_MATCH("FAILURE", "V00001", "HashKey does not match"),
	CHANNEL_IS_NOT_VALID_OR_INACTIVE("FAILURE", "V00003", "Channel is not valid or inactive"),
	TECHNICAL_ISSUE_IN_RESPONSE("FAILURE", "V00010", "Technical issue in Response"),
	PLEASE_CHECK_THE_MOBILE_NO_LENGTH("FAILURE", "V00011", "Please check the mobile no length"),
	PLEASE_CHECK_THE_MOBILE_NO_DIGIT("FAILURE", "V00012", "Please check the Mobile No digit"),
	PLEASE_INSERT_7_DIGIT_MMID("FAILURE", "V00013", "Please insert 7 Digit MMID"),
	PLEASE_CHECK_MMID_DIGIT("FAILURE", "V00014", "Please check MMID Digit"),
	PLEASE_INSERT_DIGIT_SENDER_ACCOUNT_NO("FAILURE", "V00015", "Please insert Digit Sender Account No"),
	PLEASE_CHECK_SENDER_ACCOUNT_NO_DIGIT("FAILURE", "V00016", "Please check Sender Account No Digit"),
	PLEASE_INSERT_DIGIT_BENEFICIARY_ACCOUNT_NO("FAILURE", "V00017", "Please insert Digit Beneficiary Account No"),
	PLEASE_CHECK_BENEFICIARY_ACCOUNT_NO_DIGIT("FAILURE", "V00018", "Please check Beneficiary Account No Digit"),
	PLEASE_INSERT_AMOUNT("FAILURE", "V00019", "Please insert Amount"),
	PLEASE_INSERT_MORE_THAN_ZERO_AMOUNT("FAILURE", "V00020", "Please insert more than Zero Amount"),
	PLEASE_CHECK_AMOUNT_DIGIT("FAILURE", "V00021", "Please check Amount Digit"),
	PLEASE_INSERT_12_DIGIT_AADHAAR_NO("FAILURE", "V00022", "Please insert 12 digit Aadhaar No"),
	PLEASE_CHECK_AADHAAR_NO_DIGIT("FAILURE", "V00023", "Please check Aadhaar No digit"),
	EXCEPTION_IN_CBS_FUND_TRANSFER("FAILURE", "V00024", "Exception in cbs fund transfer"),
	MMID_AND_MOBILE_NUMBER_COMBINATION_IS_WRONG("FAILURE", "V00025", "MMID and Mobile Number Combination is Wrong"),
	MESSAGE_TYPE_NOT_FOUND("FAILURE", "V00026", "Message type not found"),
	P2P_SERVICE_NOT_ENABLED_IN_REMITTER_BANK("FAILURE", "V00028", "P2P Service not enabled in Remitter Bank"),
	P2A_SERVICE_NOT_ENABLED_IN_REMITTER_BANK("FAILURE", "V00029", "Service not enabled in Remitter Bank"),
	P2U_SERVICE_NOT_ENABLED_IN_REMITTER_BANK("FAILURE", "V00030", "P2U service not enabled in Remitter Bank"),
	MERCHANT_PUSH_SERVICE_IS_NOT_ENABLED_IN_REMITTER_BANK("FAILURE", "V00031", "Merchant Push service is not enabled in Remitter Bank"),
	MERCHANT_PULL_SERVICE_IS_NOT_ENABLED_IN_REMITTER_BANK("FAILURE", "V00032", "Merchant Pull service is not enabled in Remitter Bank"),
	ISSUE_IN_IMPS_ENGINE("PENDING", "V00033", "Issue in IMPS Engine"),
	ISSUE_IN_IMPS_ENGINEs("PENDING", "V00034", "Issue in IMPS Engine"),
	PLEASE_ENTER_CORRECT_IFSC_CODE("FAILURE", "V00035", "Please enter correct IFSC code"),
	PLEASE_CHECK_IFSC_LENGTH("FAILURE", "V00036", "Please check IFSC length"),
	PLEASE_INSERT_20_DIGIT_CLIENT_REF_ID("FAILURE", "V00037", "Please insert 20 digit client Ref Id"),
	PLEASE_INSERT_CLIENT_REF_ID_IN_DIGIT("FAILURE", "V00038", "Please insert client Ref Id in Digit"),
	AMOUNT_MUST_BE_LESS_THAN_2_LACS("FAILURE", "V00039", "Amount must be less than 2 lacs"),
	INVALID_AUTHORIZATION_TOKEN("FAILURE", "V00040", "Invalid Authorization Token"),
	GETTING_ERROR_FOR_DELETE_MMID("FAILURE", "V00041", "Getting error for delete MMID"),
	GETTING_TECHNICAL_ERROR_IN_IMPS("PENDING", "V00044", "Getting technical error in imps"),
	DETAILS_ARE_NOT_FOUND("FAILURE", "V00045", "Details are not found"),
	DUPLICATE_RRN_PRESENT("FAILURE", "V00046", "Duplicate rrn present");

	private String status;
    private String errorCode;
    private String errorMsg;

    MWErrorCode(String status, String errorCode, String errorMsg) {
        this.status = status;
    	this.errorCode = errorCode;
        this.errorMsg = errorMsg;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public String getStatus() {
		return status;
	}

	@Override
    public String toString() {
        return "PDErrorCode{" +
            "errorCode='" + errorCode + '\'' +
            ", errorMsg='" + errorMsg + '\'' +
            '}';
    }
}
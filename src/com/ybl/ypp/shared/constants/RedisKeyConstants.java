package com.ybl.ypp.shared.constants;

public final class RedisKeyConstants {
	
	//partner setup table
	public static final String PARTNER_SETUP_BY_PARTNER = "ypp-partnerSetup-findByPartnerId";
	
	//card Auth Rule table
	public static final String CAR_IS_WHITE_LIST_TRUE = "ypp-cardAuthRule-CARIsWhiteListTrue";
	public static final String CAR_AUTHTYPE_PARTNER_GIFTCARD = "ypp-cardAuthRule-CARAuthTypePartnerGiftCard";
	public static final String CAR_EXIST_AUTHTYPE_PARTNER_GIFTCARD_WHITE_LIST_FALSE = "ypp-cardAuthRule-CARExistAuthTypeCodePartnerGiftCardWhiteListFalse";
	
	//gift card image table
	public static final String GIFT_CARD_IMAGE_BY_ID = "ypp-giftCardImage-findById";
	
	//partner table
    public static final String PARTNER_BY_KEY = "ypp-partner-findByKey";
    public static final String FIND_PARTNER_BY_ID = "ypp-partner-findById";
    
    //user yphub table
    public static final String USERS_BY_LOGIN_CACHE = "ypp-user-findByLogin";
    public static final String USERS_BY_EMAIL_CACHE = "ypp-user-findByEmail";
	
    //PartnerPaConfig table
    public static final String PARTNER_PA_CONFIG_BY_PARTNER = "ypp-partnerPaConfig-findByPartner";

    //Mobile Country Code Mapper
    public static final String MOBILE_COUNTRY_CODE_MAPPER_FIND_BY_MOBILE_COUNTRY_CODE_AND_STATUS_IS_UPI_ACCEPTED = "ypp-MobileCountryCodeMapper-findByMobileCountryCodeAndStatusAndIsUpiAccepted";

	public static final String MOBILE_COUNTRY_CODE_MAPPER_FIND_ALL_BY_STATUS_AND_IS_UPI_ACCEPTED_TRUE = "ypp-MobileCountryCodeMapper-findAllByStatusAndIsUpiAcceptedIsTrue";

	public static final String PARTNER_AWS_PARAMETER_STORE = "ypp-awsParameterStore-partner";
	public static final String COBANK_AWS_PARAMETER_STORE = "ypp-awsParameterStore-cobank";
	public static final String DISBURSEMENT_AWS_PARAMETER_STORE = "ypp-awsParameterStore-disburement";
	public static final String GIFT_CARD_AWS_PARAMETER_STORE = "ypp-awsParameterStore-gift-card";
	public static final String KYC_AWS_PARAMETER_STORE = "ypp-awsParameterStore-kyc";
	public static final String LIMIT_AWS_PARAMETER_STORE = "ypp-awsParameterStore-limit";
	public static final String SELLER_AWS_PARAMETER_STORE = "ypp-awsParameterStore-seller";
	public static final String SYSTEM_AWS_PARAMETER_STORE = "ypp-awsParameterStore-system";
	public static final String REPORTS_AWS_PARAMETER_STORE = "ypp-awsParameterStore-reports";
	public static final String TPT_AWS_PARAMETER_STORE = "ypp-awsParameterStore-tpt-banking";
	public static final String UPI_AWS_PARAMETER_STORE = "ypp-awsParameterStore-upi";
	public static final String SHARED_UTIL_AWS_PARAMETER_STORE = "ypp-awsParameterStore-shared-util";
	public static final String CARD_AWS_PARAMETER_STORE = "ypp-awsParameterStore-card-management";
	public static final String TRAVEL_CARD_AWS_PARAMETER_STORE = "ypp-awsParameterStore-travel-card";
	public static final String YPP_EMAIL_MODE = "ypp-emailModeJson-yphub";
	public static final String YPP_SMS_MODE = "ypp-smsModeJson-yphub";

	
	//UpiHandlers table
    public static final String UPI_HANDLERS_FINDALL = "ypp-UpiHandlers-findAll";
	
    public static final String VMN_INFO_FIND_ALL_BY_STATUS = "ypp-vmnInfo-findAllByStatus";
    
    public static final String PARAMETER_MANAGEMENT_FIND_BY_NAME = "ypp-paramaterManagement-findByName";

	private RedisKeyConstants() {
		
	}
}

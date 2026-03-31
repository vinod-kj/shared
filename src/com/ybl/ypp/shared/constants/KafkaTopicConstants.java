package com.ybl.ypp.shared.constants;

public final class KafkaTopicConstants {
	
	public static final String PARTNER_CONSUMER_SOR_TRANSACTION = "partner_consumer_sor_transaction";

    public static final String FASTAG_MANAGE_EXCEPTION = "fastag_manage_exception";
    
    public static final String PARTNER_SELLER_WELCOME_LETTER_TOPIC = "partner_seller_welcome_letter";

	public static final String PARTNER_SELLER_RISK_TXN = "partner_seller_risk_txn_request";
	
	public static final String YP_MACH_TERMINAL_REQUEST = "YPP_TERMINAL_MACH";
	
    public static final String YP_MACH_SELLER_ONBOARDING_REQUEST_TOPIC = "YPP_SELLER_MACH";
    
    public static final String KARIX_INCOMING_MISSED_CALL_CALLBACK = "KARIX_FASTAG_BALANCE";
    
    public static final String LIMIT_MS_A2A_TXN_STATUS_UPDATE = "LIMIT_MS_A2A_TXN_STATUS_UPDATE";
    
    public static final String SEND_EMAIL = "SEND_EMAIL";
    
    public static final String SEND_SMS = "SEND_SMS";

	public static final String PARTNER_CALLBACK_REQUEST_TOPIC = "partner_callback_request";


    private KafkaTopicConstants() {
    }
}

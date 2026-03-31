package com.ybl.ypp.shared.service.sms;

public final class SharedSMSMessageConstants {

    private SharedSMSMessageConstants() {}
    
    private static final String CLOSING_TEXT =  "%n%nWarm Regards,%nYES BANK LTD";
    
    //Format for updating Due-Dilligence status of the seller
    public  static final String UPGRADE_SELLER_DUE_DILIGENCE_TYPE = "UPGRADE_SELLER_DUE_DILIGENCE";

    public  static final String UPGRADE_SELLER_DUE_DILIGENCE = "%s is the OTP for upgrading your limit for UPI Collection. Do NOT disclose it to anyone. -YES BANK LTD";
    
    public static final String  YPBIZ_RESET_PASSCODE_OTP = "%s is the OTP to reset passcode on YES PAY Biz App. Please do not share this with anyone. -YES BANK LTD";
    
    public static final String  YPBIZ_RESET_PASSCODE_OTP_VALUE = " YPBIZ_RESET_PASSCODE_OTP";
    
    public static final String YPHUB_PASSWORD_RESET_OTP =  "YPHUB_PASSWORD_RESET_OTP";

    //Format Parameter: OTP
    public static final String YPHUB_PASSWORD_RESET_MESSAGE = "Dear User, %s is the OTP to reset password for your YP Hub Portal login. Do NOT disclose it to anyone." + CLOSING_TEXT;
    private static final String CLOSING_TEXT_WL =  "%nRegards, -YES BANK LTD";

    public static final String WELCOME_LETTER_MESSAGE ="Dear Merchant, %s is the OTP to access your welcome letter on YES PAY HUB Portal." + CLOSING_TEXT_WL;
    
    public static final String WELCOME_LETTER_MESSAGE_VALUE ="WELCOME_LETTER_OTP";

    public static final String  E_RUPI = " ERUPI_VOUCHER_REDEMPTION_OTP";

    public static final String E_RUPI_MESSAGE ="Dear Customer, OTP for eRUPI voucher redemption at %s is %s. Do not share with any unauthorized entity. - YES BANK LTD";
    
    public  static final String E_RUPI_QR_VALIDATION_MESSAGE = "%s is the OTP sent on your registered mobile number to view and download the e-RUPI Voucher QR. Please do not share this with anyone. -YES BANK LTD.";

    public  static final String E_RUPI_QR_VALIDATION_MESSAGE_VALUE = "ERUPI_DYNAMIC_URL_OTP";
    public static final String WELCOME_LETTER_OPT_OUT_SELLER ="%s is the OTP for opting out of UPI QR services. Do NOT disclose it to anyone. -YES BANK LTD";
    
    public static final String PS_OPT_OUT_OTP ="PS_OPT_OUT_OTP";

    public static final String TC_LEAD_PDF_OTP_MESSAGE ="%s is the OTP to access Travel Card Application Form. Please do not share with anyone. -YES BANK";
    
    public static final String TC_LEAD_PDF_OTP_MESSAGE_VALUE ="TC_LEAD_PDF_OTP_MESSAGE";

    public static final String INWARD_SMS = "%s is your One Time Passcode (OTP) to proceed with registration on %s app. OTP ID  %s. Do not share your OTP with anyone. %s Regards -YES BANK LTD.";
    
    public static final String YPNXT_ANDROID_REGISTRATION_OTP_VALUE = "YPNXT_ANDROID_REGISTRATION_OTP";
    public static final String YPNXT_ANDROID_REGISTRATION_OTP = "%s is your One Time Passcode (OTP) to proceed with registration on YES PAY Next app. OTP ID - %s . Do not share your OTP with anyone. %s . Regards -YES BANK LTD";


}
package com.ybl.ypp.shared.constants;

import java.net.URI;
import java.util.Arrays;
import java.util.List;


/**
 * Application constants.
 */
public final class Constants {

    public static final String HYPHEN = "-";
    public static final String COLON = ":";
    public static final String YPP_API_ERROR_CODE = "YPP";
    public static final String UPI_WRAPPER_ID = "UPI-TPT";
    public static final String YPP_ERROR_CODE = "YPP_ERROR_CODE";
    public static final String YPP_ERROR_MESSAGE = "YPP_ERROR_MESSAGE";
    public static final String YPP404 = "YPP404";
    public static final String SOMETHING_WENT_WRONG = "Something went wrong";
    public static final String YPP_ERROR_TYPE = "YPP_ERROR_TYPE";
    public static final String DUPLICATE_FIELD = "Duplicate field";
    public static final String POBO_TRANSACTION_REQUEST_TOPIC = "pobo_transaction_request";
    public static final String PARTNER_CALLBACK_REQUEST_TOPIC = "partner_callback_request";
    public static final String INTERNATIONAL_MNO_ACCEPTED = "INTERNATIONAL_MNO_ACCEPTED";
	public static final String V1 = "v1";
	public static final String V2 = "v2";
	public static final String SUCCESS = "SUCCESS";
	public static final String ORDER_ID_REGEX = "^[-._]*([a-zA-Z0-9][-._]*)+$";


	public static final List<String> servicingServiceTypeList = Arrays.asList("BBPS", "RECHARGE", "GIFT_CARD", "WALLET_TOPUP",
			"VOUCHER_PURCHASE", "FUND_TRANSFER", "CARD_PAYMENT", "FASTAG_ISSUANCE", "UPI_PAYMENT",
			"PREPAID_WALLET_LOAD", "CC_PAYMENT", "TRAVEL_CARD_LOAD");
	public static final String BS015 = "BS015";
    private Constants() {
    }
}

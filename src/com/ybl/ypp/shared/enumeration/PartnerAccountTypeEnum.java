package com.ybl.ypp.shared.enumeration;

public enum PartnerAccountTypeEnum {

	LOAD_POOL("load_pool"), TRANSFER_POOL("transfer_pool"), NEUTRALIZE_POOL("neutralize_pool"),
	COMMISSION_RECEIVABLE_POOL("commission_receivable_pool"), GST_PAYABLE_POOL("gst_payable_pool"),
	HOLD_POOL("hold_pool"), MERCHANT_POOL("merchant_pool"), PARTNER_FEE_POOL("partner_fee_pool"),
	GIFT_CARD_PAYABLE("gift_card_payable"), IMPS_PAYABLE_POOL("imps_payable_pool"),
	NEFT_PAYABLE_POOL("neft_payable_pool"), RTGS_PAYABLE_POOL("rtgs_payable_pool"),
	UPI_PAYABLE_POOL("upi_payable_pool"), ECOLLECT_LOAD_POOL("ecollect_load_pool"), OD_LOAD_POOL("od_load_pool"),
	MINDGATE_PAYABLE_POOL("mindgate_payable_pool"), SELLER_RECOVERY_POOL("seller_recovery_pool"),
	MW_IMPS_PAYABLE_POOL("mw_imps_payable_pool"), CONSUMER_PAYABLE_POOL("consumer_payable_pool"),
	CLIENT_RECEIVABLE_POOL("client_receivable_pool"), LIMIT_PAYABLE_POOL_WALLET("limit_payable_pool_wallet"),
	PARTNER_RECEIVABLE_POOL_WALLET("partner_receivable_pool_wallet"), CBS_PAYABLE_POOL("cbs_payable_pool"),
	FD_PAYABLE_POOL_WALLET("fd_payable_pool"), PAY1_PAYABLE_POOl("pay1_payable_pool"),
	BBPS_PAYABLE_POOL("bbps_payable_pool"), PAY1_TXN_CLAIM_TAT("pay1_txn_claim_tat"),
	PAY1_PAYABLE_POOL("pay1_payable_pool"),MG_UPI_PAYABLE_POOL("mg_upi_payable_pool"),
	MONEY_SEND_PAYABLE_POOL("money_send_payable_pool"), 
    VISA_DIRECT_PAYABLE_POOL("visa_direct_payable_pool"),
    LEAF_CLEARTRIP_PAYABLE_POOL("leaf_cleartrip_payable_pool"),
    LEAF_BBPS_PAYABLE_POOL("leaf_bbps_payable_pool"),
	C2C_INTERMEDIARY_POOL_WALLET("c2c_intermediary_pool_wallet"),
	CBS_RECEIVABLE_POOL_WALLET("cbs_load_pool"),
	SELLER_RECEIVABLE_POOL("seller_receivable_pool"),
	M2P_MONEY_SEND_POOL_WALLET("m2p_money_send_payable_pool"), 
	M2P_VISA_DIRECT_POOL_WALLET("m2p_visa_direct_payable_pool"),
	SELLER_REFUND_INTERMEDIARY_POOL("seller_refund_intermediary_pool"),
	SELLER_FEE_POOL_WALLET("seller_fee_pool"), 
	SELLER_FEE_GST_POOL_WALLET("seller_fee_gst_pool"),
	VOUCHAGRAM_PAYABLE_POOL_WALLET("vouchagram_payable_pool"),
	JUSPAY_MONEY_SEND_PAYABLE_POOL("juspay_money_send_payable_pool"),
	JUSPAY_VISA_DIRECT_POOL_WALLET("juspay_visa_direct_payable_pool"),
	PS_FEE_POOL_WALLET("ps_fee_pool_wallet"),
	YPNXT_REWARDS_PAID_POOL("ypnxt_rewards_paid_pool"),
	SELLER_REFUND_POOL("seller_refund_pool"),
	LIMIT_REFURBISH_POOL("limit_refurbish_pool"),
	PS_UNCLAIMED_FUNDS_POOL_WALLET("ps_unclaimed_funds_pool_wallet"),
	OCL_UPI_PAYABLE_POOL("ocl_upi_payable_pool"),
	OCL_UPI_PAYABLE_POOL_1("ocl_upi_payable_pool_1"),
	OCL_UPI_PAYABLE_POOL_2("ocl_upi_payable_pool_2"),
	OCL_UPI_PAYABLE_POOL_3("ocl_upi_payable_pool_3"),
	OCL_UPI_PAYABLE_POOL_4("ocl_upi_payable_pool_4"),
	OCL_UPI_PAYABLE_POOL_5("ocl_upi_payable_pool_5"),
	OCL_UPI_PAYABLE_POOL_6("ocl_upi_payable_pool_6"),
	OCL_UPI_PAYABLE_POOL_7("ocl_upi_payable_pool_7"),
	OCL_UPI_PAYABLE_POOL_8("ocl_upi_payable_pool_8"),
	OCL_UPI_PAYABLE_POOL_9("ocl_upi_payable_pool_9"),
	MG6_UPI_PAYABLE_POOL("mg6_upi_payable_pool"),
	FASTAG_FEE_POOL_WALLET("fastag_fee_pool"),
	FASTAG_FEE_GST_POOL_WALLET("fastag_fee_gst_pool"),
	FT2_IMPS_PAYABLE_POOL_WALLET("ft2_imps_payable_pool"),
    LIMIT_RECIEVABLE_POOL_WALLET("limit_receivable_pool"),
    PARTNER_PAYABLE_POOL_WALLET("partner_payable_pool"),
	MW_BBPS_PAYABLE_POOL_WALLET("mw_bbps_payable_pool_wallet"),
	MS_A2A_RECEIVABLE_POOL("ms_a2a_receivable_pool"),
	PG_SELLER_RECOVERY_POOL("pg_seller_recovery_pool"),
	FTX_IMPS_PAYABLE_POOL("ftx_imps_payable_pool"),
    FTX_NEFT_PAYABLE_POOL("ftx_neft_payable_pool"),
    FTX_RTGS_PAYABLE_POOL("ftx_rtgs_payable_pool"),
    FTX_A2A_PAYABLE_POOL("ftx_a2a_payable_pool");	
	
	
	
	PartnerAccountTypeEnum(String name) {
		this.name = name;
	}

	private String name;

	public String getName() {
		return name;
	}

	@Override
	public String toString() {
		return "PartnerAccountTypeEnum{" + "name='" + name + '\'' + '}';
	}
}

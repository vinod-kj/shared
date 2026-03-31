package com.ybl.ypp.shared.enumeration;

public enum AccountTypeEnum {

    HOLD_POOL("hold_pool"), IMPS_PAYABLE_POOL("imps_payable_pool"),
    NEFT_PAYABLE_POOL("neft_payable_pool"), RTGS_PAYABLE_POOL("rtgs_payable_pool"),
    UPI_PAYABLE_POOL("upi_payable_pool"), ECOLLECT_LOAD_POOL("ecollect_load_pool"),
    PARTNER_CLIENT_NEUTRALIZE_POOL("partner_client_neutralize_pool"), MW_IMPS_PAYABLE_POOL("mw_imps_payable_pool"),
    PARTNER_PA_RECEIVABLE_POOL("pa_disbursement_pool"), JUSPAY_UPI_RECEIVABLE_POOL("upi_load_pool"),
    PARTNER_PA_NEUTRALIZE_POOL("pa_neutralize_pool"), PARTNER_SELLER_NEUTRALIZE_POOL("seller_neutralize_pool"),
    SELLER_RECOVERY_POOL("seller_recovery_pool"), CBS_RECEIVABLE_POOL_WALLET("cbs_load_pool"),
    GIFT_CARD_PAYABLE_POOL("gift_card_payable"), CBS_PAYABLE_POOL("cbs_payable_pool"),
    PAY1_PAYABLE_POOl("pay1_payable_pool"),
    MG_UPI_RECEIVABLE_POOL("mg_upi_receivable_pool"),
    CREDIT_ADJUSTMENT_POOL("credit_adjustment_pool"),
    BBPS_PAYABLE_POOL("bbps_payable_pool"), PARTNER_RECEIVABLE_POOL_WALLET("partner_receivable_pool_wallet"), CLIENT_RECEIVABLE_POOL("client_receivable_pool"), CONSUMER_PAYABLE_POOL("consumer_payable_pool"), LIMIT_PAYABLE_POOL_WALLET("limit_payable_pool_wallet"),
    FD_PAYABLE_POOL_WALLET("fd_payable_pool") ,PARTNER_CONSUMER_NEUTRALIZE_POOL("partner_consumer_neutralize_pool"),
    MG_UPI_PAYABLE_POOL("mg_upi_payable_pool"), C2C_INTERMEDIARY_POOL_WALLET("c2c_intermediary_pool_wallet"),PREPAID_WALLET_PAYABLE_POOL("prepaid_wallet_load"),
    M2P_MONEY_SEND_POOL_WALLET("m2p_money_send_payable_pool"),M2P_VISA_DIRECT_POOL_WALLET("m2p_visa_direct_payable_pool"),
    JUSPAY_MONEY_SEND_POOL_WALLET("juspay_money_send_payable_pool"),JUSPAY_VISA_DIRECT_POOL_WALLET("juspay_visa_direct_payable_pool"),
    SELLER_RECEIVABLE_POOL("seller_receivable_pool"),
	SELLER_REFUND_INTERMEDIARY_POOL("seller_refund_intermediary_pool"),
	SELLER_FEE_POOL_WALLET("seller_fee_pool"), 
	SELLER_FEE_GST_POOL_WALLET("seller_fee_gst_pool"),
    VOUCHAGRAM_PAYABLE_POOL_WALLET("vouchagram_payable_pool"),
    SARVATRA_CBDC_RECEIVABLE_POOL("sarvatra_cbdc_receivable_pool"),
 	PS_FEE_POOL_WALLET("ps_fee_pool_wallet"),
    TSP_SELLER_RECEIVABLE_POOL("tsp_seller_receivable_pool"),
    PN_SELLER_RECEIVABLE_POOL("pn_seller_receivable_pool"),
    M2P_FASTAG_PAYABLE_POOL("m2p_fastag_payable_pool"),
    TSP_FASTAG_POOL("tsp_fastag_load_pool"),
   	COMMISSION_RECEIVABLE_POOL("commission_receivable_pool"),
 	COMMISSION_RECEIVABLE_GST_PAYABLE_POOL("commission_receivable_gst_payable_pool"),
 	SELLER_REFUND_POOL("seller_refund_pool"),

 	FASTAG_SPEND_RECOVERY_POOL("fastag_spend_recovery_pool"),
 	FASTAG_EXPENSE_POOL ("fastag_expense_pool"),
 	M2P_TC_PAYABLE_POOL("m2p_tc_payable_pool"),
 	JUSPAY_UPI_PAYABLE_POOL("juspay_upi_payable_pool"),
 	PS_UNCLAIMED_FUNDS_POOL_WALLET ("ps_unclaimed_funds_pool_wallet"),
    OCL_UPI_PAYABLE_POOL("ocl_upi_payable_pool"),
    PARTNER_ROUTING_CONSUMER_NEUTRALIZE_POOL("partner_routing_consumer_neutralize_pool"),
    YPNXT_EXPENSE_POOL_WALLET("ypnxt_expense_pool"),
    PARTNER_PAYABLE_POOL_WALLET("partner_payable_pool"),
    CC_PAYABLE_POOL("cc_payable_pool"),
    JP_UPI_PAYABLE_POOL("jp_upi_payable_pool"),
    MG6_UPI_PAYABLE_POOL("mg6_upi_payable_pool"),
     CLIENT_PAYABLE_POOL_WALLET("client_payable_pool"),
	CONSUMER_RECEIVABLE_POOL_WALLET("consumer_receivable_pool"),
    PARTNER_CL_PAYABLE_POOL("partner_cl_payable_pool"),
    FASTAG_FEE_POOL_WALLET("fastag_fee_pool"),
	MS_A2A_RECEIVABLE_POOL("ms_a2a_receivable_pool"),
	FASTAG_FEE_GST_POOL_WALLET("fastag_fee_gst_pool"),
    FD_PAYABLE_POOL("fd_payable_pool"),
	CLUPI_PAYABLE_POOL("clupi_payable_pool"),

	PREPAID_FEES_PAYABLE_POOL("prepaid_wallet_fees"),
	PREPAID_FEES_GST_PAYABLE_POOL("prepaid_wallet_fees_gst"),
    TMB_COOPERATIVE_RECEIVABlLE_POOL("tmb_cobank_receivable_pool"),
	JUSPAY_BBPS_PAYABLE_POOL("juspay_bbps_payable"),
	FT_PAYABLE_POOL("ft_payable_pool"),
    MS_A2A_PAYABLE_POOL("ms_a2a_payable_pool"),
	APPR_MF_PAYABLE_POOL("appr_mf_payable_pool"),
	FINONE_PL_PAYABLE_POOL("finone_pl_payable_pool"),
    FD_PAYOUT_RECEIVABLE_POOL("fd_payout_receivable_pool");
  





    AccountTypeEnum(String name) {
        this.name = name;
    }

    private String name;

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "PartnerAccountTypeEnum{" +
            "name='" + name + '\'' +
            '}';
    }
}

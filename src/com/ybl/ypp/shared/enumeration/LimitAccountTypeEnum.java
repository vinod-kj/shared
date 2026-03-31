package com.ybl.ypp.shared.enumeration;

public enum LimitAccountTypeEnum {

    HOLD_POOL("hold_pool"), IMPS_PAYABLE_POOL("imps_payable_pool"),
    NEFT_PAYABLE_POOL("neft_payable_pool"), RTGS_PAYABLE_POOL("rtgs_payable_pool"),
    UPI_PAYABLE_POOL("upi_payable_pool"), ECOLLECT_LOAD_POOL("ecollect_load_pool"),
    PARTNER_CLIENT_NEUTRALIZE_POOL("partner_client_neutralize_pool"),
	PARTNER_PA_RECEIVABLE_POOL("pa_disbursement_pool"), CBS_RECEIVABLE_POOL_WALLET("cbs_load_pool"), CBS_PAYABLE_POOL("cbs_payable_pool"), 
	MW_IMPS_PAYABLE_POOL("mw_imps_payable_pool"),  
	PARTNER_PA_NEUTRALIZE_POOL("pa_neutralize_pool"), PARTNER_SELLER_NEUTRALIZE_POOL("seller_neutralize_pool"), PARTNER_CONSUMER_NEUTRALIZE_POOL("partner_consumer_neutralize_pool"),
	JUSPAY_UPI_RECEIVABLE_POOL("upi_load_pool"), MG_UPI_RECEIVABLE_POOL("mg_upi_receivable_pool"), MG_UPI_PAYABLE_POOL("mg_upi_payable_pool"),
	
	CREDIT_ADJUSTMENT_POOL("credit_adjustment_pool"),
	SARVATRA_CDBC_POOL("sarvatra_cbdc_receivable_pool"),
	PS_FEE_POOL_WALLET("ps_fee_pool_wallet"),
	COMMISSION_RECEIVABLE_POOL("commission_receivable_pool"),
	COMMISSION_RECEIVABLE_GST_PAYABLE_POOL("commission_receivable_gst_payable_pool"),
	PN_SELLER_RECEIVABLE_POOL("pn_seller_receivable_pool"), TSP_SELLER_RECEIVABLE_POOL("tsp_seller_receivable_pool"),
	 TSP_FASTAG_LOAD_POOL("tsp_fastag_load_pool"),
	JUSPAY_UPI_PAYABLE_POOL("juspay_upi_payable_pool"),
	PARTNER_ROUTING_CONSUMER_NEUTRALIZE_POOL("partner_routing_consumer_neutralize_pool"),
	YPNXT_EXPENSE_POOL_WALLET("ypnxt_expense_pool"),
	YPNXT_REWARDS_REDEEM_POOL("ypnxt_rewards_redeemed_pool"), YPNXT_EXP_POOL("ypnxt_expense_pool"),
	PARTNER_CL_PAYABLE_POOL("partner_cl_payable_pool"),
	MS_A2A_RECEIVABLE_POOL("ms_a2a_receivable_pool"),
	MS_A2A_PAYABLE_POOL("ms_a2a_payable_pool"),
	TMB_COOPERATIVE_RECEIVABlLE_POOL("tmb_cobank_receivable_pool"),
	APPR_MF_PAYABLE_POOL("appr_mf_payable_pool"),
	FINONE_PL_PAYABLE_POOL("finone_pl_payable_pool"),
	FD_PAYOUT_RECEIVABLE_POOL("fd_payout_receivable_pool");


    LimitAccountTypeEnum(String name) {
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

package com.ybl.ypp.shared.enumeration;

/**
 * The PPISystemAccountEnum enumeration.
 */
public enum PPISystemAccountEnum {
	LOAD_POOL("load_pool"), NETWORK_POOL("network_pool"), NEUTRALIZE_POOL("neutralize_pool"),
	COMMISSION_PAYABLE_POOL("commission_payable_pool"), PARTNER_GST_POOL("partner_gst_pool"),
	COMMISSION_RECEIVABLE_POOL("commission_receivable_pool"), GST_PAYABLE_POOL("gst_payable_pool"),
	EXPENSE_POOL("expense_pool"), PARTNER_TDS_POOL("partner_tds_pool"), HOLD_POOL("hold_pool"),
	MERCHANT_POOL("merchant_pool"), COMMISSION_NEUTRALIZE_POOL("commission_neutralize_pool"),
	CUSTOMER_FEE_POOL("customer_fee_pool"), PARTNER_FEE_POOL("partner_fee_pool"),LIMIT_RECEIVABLE_POOL("limit_load_pool"),
	COMMISSION_RECEIVABLE_GST_PAYABLE_POOL("commission_receivable_gst_payable_pool"),
	CUSTOMER_FEE_GST_PAYABLE_POOL("customer_fee_gst_payable_pool"),GST_EXPENSE_POOL("gst_expense_pool"),
	PARTNER_PG_RECEIVABLE_POOL("partner_pg_receivable_pool"), MW_IMPS_PAYABLE_POOL("mw_imps_payable_pool"),
	CBS_PAYABLE_POOL("cbs_payable_pool"),IMPS_PAYABLE_POOL("imps_payable_pool"),NEFT_PAYABLE_POOL("neft_payable_pool"),
	WALLET_TRANSFER_INTERMEDIARY_POOL("wallet_transfer_intermediary_pool"),
	PARTNER_ADHOC_LOAD_POOL("partner_adhoc_load_pool"), E_COLLECT_RECEIVABLE_POOL("e_collect_receivable_pool"),
	OFFLINE_INTERMEDIARY_POOL("offline_intermediary_pool"),OFFLINE_PAYABLE_INTERMEDIARY_POOL("offline_payable_intermediary_pool"),
	M2P_OFFLINE_LOAD_POOL("m2p_offline_load_pool"),M2P_OFFLINE_SPEND_POOL("offline_spend_pool"),
	ONLINE_MERCHANT_PAYABLE_POOL("online_merchant_payable_pool"),SELLER_RECIEVABLE_POOL("seller_receivable_pool"),PPI_NEUTRALIZE_POOL("ppi_neutralize_pool"),
	PAYTM_MERCHANT_PAYABLE_POOL("paytm_merchant_payable_pool")
	;
	
	PPISystemAccountEnum(String name) {
	        this.name = name;
	    }

	    private String name;

	    public String getName() {
	        return name;
	    }

	    @Override
	    public String toString() {
	        return "PPISystemAccountEnum{" +
	            "name='" + name + '\'' +
	            '}';
	    }
}

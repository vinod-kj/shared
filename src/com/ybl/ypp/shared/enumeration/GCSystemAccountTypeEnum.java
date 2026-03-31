package com.ybl.ypp.shared.enumeration;

public enum GCSystemAccountTypeEnum {
    LOAD_POOL("load_pool"), NETWORK_POOL("network_pool"), NEUTRALIZE_POOL("neutralize_pool"),
    COMMISSION_PAYABLE_POOL("commission_payable_pool"), PARTNER_GST_POOL("partner_gst_pool"),
    COMMISSION_RECEIVABLE_POOL("commission_receivable_pool"), GST_PAYABLE_POOL("gst_payable_pool"),
    EXPENSE_POOL("expense_pool"), PARTNER_TDS_POOL("partner_tds_pool"), HOLD_POOL("hold_pool"),
    MERCHANT_POOL("merchant_pool"), COMMISSION_NEUTRALIZE_POOL("commission_neutralize_pool"),
    CUSTOMER_FEE_POOL("customer_fee_pool"), PARTNER_FEE_POOL("partner_fee_pool"),LIMIT_RECEIVABLE_POOL("limit_load_pool"),
    COMMISSION_RECEIVABLE_GST_PAYABLE_POOL("commission_receivable_gst_payable_pool"),
    CUSTOMER_FEE_GST_PAYABLE_POOL("customer_fee_gst_payable_pool"),GST_EXPENSE_POOL("gst_expense_pool"),
    GC_UNCLAIMED_POOL("gc_unclaimed_pool");
	
    GCSystemAccountTypeEnum(String name) {
        this.name = name;
    }

    private String name;

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "GCSystemAccountTypeEnum{" +
            "name='" + name + '\'' +
            '}';
    }
}

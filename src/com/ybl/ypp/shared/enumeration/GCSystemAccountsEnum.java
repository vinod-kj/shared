package com.ybl.ypp.shared.enumeration;

public enum GCSystemAccountsEnum {
    PARTNER_RECEIVABLE_POOL_WALLET("Partner Receivable Pool Wallet"), M2P_RUPAY_PAYABLE_POOL_WALLET("M2P Rupay Payable Pool Wallet"),
    COMMISSION_PAYABLE_POOL_WALLET(" Commission Payable Pool Wallet"),
    COMMISSION_RECEIVABLE_POOL_WALLET("Commission Receivable Pool Wallet"), GST_PAYABLE_POOL_WALLET("GST Payable Pool Wallet"),
    EXPENSE_POOL_WALLET("Expense Pool Wallet"), PARTNER_TDS_POOL_WALLET("Partner TDS Pool Wallet"),
    HOLD_POOL_WALLET("Hold Pool Wallet"), CUSTOMER_FEE_POOL_WALLET("Customer Fee Pool Wallet"),
    PARTNER_FEE_POOL_WALLET("Partner Fee Pool Wallet"), GST_EXPENSE_POOL_WALLET("GST Expense Pool Wallet"), MERCHANT_PAYABLE_WALLET(" payable wallet"),
    PARTNER_BUSINESS_COMMISSION_NEUTRALIZE_WALLET(" Commission Neutralize Wallet"), PARTNER_BUSINESS_GEFU_NEUTRALIZE_WALLET(" Gefu Neutralize Wallet");

    GCSystemAccountsEnum(String name) {
        this.name = name;
    }

    private String name;

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "GCSystemAccountsEnum{" +
            "name='" + name + '\'' +
            '}';
    }
}

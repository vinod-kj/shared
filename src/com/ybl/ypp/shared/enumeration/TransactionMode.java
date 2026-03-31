package com.ybl.ypp.shared.enumeration;

/**
 * The TransactionMode enumeration.
 */
public enum TransactionMode {
    ATM,  POS,  ECOM,  QR,IMPS,NEFT,RTGS,UPI,A2A;

    public static TransactionMode fromString(String text) {
        for (TransactionMode b : TransactionMode.values()) {
            if (b.name().equalsIgnoreCase(text)) {
                return b;
            }
        }
        return null;
    }
}

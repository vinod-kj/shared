package com.ybl.ypp.shared.enumeration;

/**
 * The PurchaserTypeEnum enumeration.
 */
public enum PurchaserTypeEnum {
    INDIVIDUAL("I"),  ENTERPRISE("E");

    private String value;

    PurchaserTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}

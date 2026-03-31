package com.ybl.ypp.shared.enumeration;

public enum GenderEnum {

    M, F, T;

    public static GenderEnum fromString(String text) {
        for (GenderEnum b : GenderEnum.values()) {
            if (b.name().equalsIgnoreCase(text)) {
                return b;
            }
        }
        return null;
    }
}

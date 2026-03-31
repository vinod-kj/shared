package com.ybl.ypp.shared.enumeration;

public enum AlgorithmEnum {
    AES_GCM_ALGORITHM(Constants.AES_GCM_ALGORITHM, Constants.AES_GCM_PADDING),
    AES_CBC_ALGORITHM(Constants.AES_CBC_ALGORITHM, Constants.AES_CBC_PADDING),
    RSA_ECB_ALGORITHM(Constants.RSA_ECB_ALGORITHM, Constants.RSA_ECB_PADDING);
    private final String type;
    private final String padding;

    AlgorithmEnum(String type, String padding) {
        this.type = type;
        this.padding = padding;
    }

    public String getType() {
        return type;
    }

    public String getPadding() {
        return padding;
    }

    @Override
    public String toString() {
        return "AlgorithmEnum{" + "type='" + type + '\'' + "padding='" + padding + '}';
    }

    public static class Constants {
        public static final String AES_CBC_ALGORITHM = "AESCBCEncryptionDecryption";
        public static final String AES_CBC_PADDING = "AES/CBC/PKCS5PADDING";
        public static final String AES_GCM_ALGORITHM = "AESGCMEncryptionDecryption";
        public static final String AES_GCM_PADDING = "AES/GCM/NoPadding";
        public static final String RSA_ECB_ALGORITHM = "RSAECBEncryptionDecryption";
        public static final String RSA_ECB_PADDING = "RSA/ECB/PKCS1PADDING";
    }
}

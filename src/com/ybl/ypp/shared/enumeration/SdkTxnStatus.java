package com.ybl.ypp.shared.enumeration;

public enum SdkTxnStatus {
    BOOKED(0, "B"), SUCCESS(1, "S"), PENDING(2, "P"), FAILED(3, "F"), TIMEOUT(4, "T");

    private final int status;
    private final String yblStatus;

    SdkTxnStatus(int status, String upiStatus) {
        this.status = status;
        this.yblStatus = upiStatus;
    }

    public int getStatus() {
        return status;
    }


    public String getYblStatus() {
        return yblStatus;
    }

    public static SdkTxnStatus getNameByStatus(int status) {
        for (SdkTxnStatus statusEnum : SdkTxnStatus.values()) {
            if (statusEnum.getStatus() == status)
                return statusEnum;
        }
        return null;
    }

    public static SdkTxnStatus getByYblStatus(String upiStatus) {
        for (SdkTxnStatus statusEnum : SdkTxnStatus.values()) {
            if (statusEnum.getYblStatus().equalsIgnoreCase(upiStatus))
                return statusEnum;
        }
        return null;
    }

}

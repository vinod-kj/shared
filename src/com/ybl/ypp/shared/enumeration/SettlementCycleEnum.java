package com.ybl.ypp.shared.enumeration;

/**
 * The SettlementCycleEnum enumeration.
 */
public enum SettlementCycleEnum {
	CYCLE0(4), CYCLE1(10), CYCLE2(13), CYCLE3(16), CYCLE4(19), CYCLE5(22), MANUAL_CYCLE0(3), MANUAL_CYCLE1(9), MANUAL_CYCLE2(12),
	MANUAL_CYCLE3(15), MANUAL_CYCLE4(18), MANUAL_CYCLE5(21);

    SettlementCycleEnum(final int cycleValue) {
        this.cycleValue = cycleValue;
    }

    private final Integer cycleValue;

    public int getCycleValue() {
        return this.cycleValue;
    }
    
}

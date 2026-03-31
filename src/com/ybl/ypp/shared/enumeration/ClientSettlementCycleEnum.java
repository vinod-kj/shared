package com.ybl.ypp.shared.enumeration;

/**
 * The SettlementCycleEnum enumeration.
 */
public enum ClientSettlementCycleEnum {
    CYCLE0("CYCLE0"), CYCLE1("CYCLE1"), CYCLE2("CYCLE2"), CYCLE3("CYCLE3"), CYCLE4("CYCLE4"), CYCLE5("CYCLE5");
    
    ClientSettlementCycleEnum(String name) {
        this.name = name;
    }

    private String name;

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "ClientSettlementCycleEnum{" +
            "name='" + name + '\'' +
            '}';
    }
}

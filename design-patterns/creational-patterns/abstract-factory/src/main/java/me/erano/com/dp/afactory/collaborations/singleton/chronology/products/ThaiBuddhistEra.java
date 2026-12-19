package me.erano.com.dp.afactory.collaborations.singleton.chronology.products;

import java.time.DateTimeException;

// ConcreteProduct (ThaiBuddhist ailesi)
public enum ThaiBuddhistEra implements Era {

    BEFORE_BE, BE;

    public static ThaiBuddhistEra of(int eraValue) {
        if (eraValue < 0 || eraValue > 1) {
            throw new DateTimeException("Invalid era: " + eraValue);
        }
        return values()[eraValue];
    }

    @Override
    public int getValue() {
        return ordinal();
    }
}

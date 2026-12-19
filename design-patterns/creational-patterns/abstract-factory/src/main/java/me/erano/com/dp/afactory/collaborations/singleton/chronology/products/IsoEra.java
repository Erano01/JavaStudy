package me.erano.com.dp.afactory.collaborations.singleton.chronology.products;

import java.time.DateTimeException;

// ConcreteProduct (Iso ailesi)
public enum IsoEra implements Era {

    BCE, CE;

    public static IsoEra of(int eraValue) {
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

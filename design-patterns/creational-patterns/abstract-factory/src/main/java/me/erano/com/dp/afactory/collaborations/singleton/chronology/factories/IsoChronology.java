package me.erano.com.dp.afactory.collaborations.singleton.chronology.factories;

import java.time.LocalDate;

import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.ChronoLocalDate;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.ChronoPeriod;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.Era;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.IsoDate;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.IsoEra;

// ConcreteFactory + Singleton -> java.time.chrono.IsoChronology
// State tutmadığı için tek örneği her yerde paylaşılır.
public final class IsoChronology implements Chronology {

    public static final IsoChronology INSTANCE = new IsoChronology();

    private IsoChronology() {
    }

    @Override
    public ChronoLocalDate date(int year, int month, int dayOfMonth) {
        return new IsoDate(LocalDate.of(year, month, dayOfMonth));
    }

    @Override
    public ChronoLocalDate date(LocalDate isoDate) {
        return new IsoDate(isoDate);
    }

    @Override
    public Era eraOf(int eraValue) {
        return IsoEra.of(eraValue);
    }

    @Override
    public ChronoPeriod period(int years, int months, int days) {
        return new ChronoPeriod(this, years, months, days);
    }

    @Override
    public String toString() {
        return "Iso";
    }
}

package me.erano.com.dp.afactory.collaborations.singleton.chronology.factories;

import java.time.LocalDate;

import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.ChronoLocalDate;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.ChronoPeriod;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.Era;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.ThaiBuddhistDate;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.ThaiBuddhistEra;

// ConcreteFactory + Singleton -> java.time.chrono.ThaiBuddhistChronology
// State tutmadığı için tek örneği her yerde paylaşılır.
public final class ThaiBuddhistChronology implements Chronology {

    public static final ThaiBuddhistChronology INSTANCE = new ThaiBuddhistChronology();

    private ThaiBuddhistChronology() {
    }

    @Override
    public ChronoLocalDate date(int year, int month, int dayOfMonth) {
        return new ThaiBuddhistDate(LocalDate.of(year - ThaiBuddhistDate.YEARS_DIFFERENCE, month, dayOfMonth));
    }

    @Override
    public ChronoLocalDate date(LocalDate isoDate) {
        return new ThaiBuddhistDate(isoDate);
    }

    @Override
    public Era eraOf(int eraValue) {
        return ThaiBuddhistEra.of(eraValue);
    }

    @Override
    public ChronoPeriod period(int years, int months, int days) {
        return new ChronoPeriod(this, years, months, days);
    }

    @Override
    public String toString() {
        return "ThaiBuddhist";
    }
}

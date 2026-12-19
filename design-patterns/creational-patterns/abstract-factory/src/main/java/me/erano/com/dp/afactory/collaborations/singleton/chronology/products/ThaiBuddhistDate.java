package me.erano.com.dp.afactory.collaborations.singleton.chronology.products;

import java.time.LocalDate;

import me.erano.com.dp.afactory.collaborations.singleton.chronology.factories.ThaiBuddhistChronology;

// ConcreteProduct (ThaiBuddhist ailesi) -> java.time.chrono.ThaiBuddhistDate
// Ay ve günler ISO ile aynıdır, yıl 543 ileridedir.
public final class ThaiBuddhistDate implements ChronoLocalDate {

    public static final int YEARS_DIFFERENCE = 543;

    private final LocalDate isoDate;

    public ThaiBuddhistDate(LocalDate isoDate) {
        this.isoDate = isoDate;
    }

    @Override
    public Era getEra() {
        return getYear() >= 1 ? ThaiBuddhistEra.BE : ThaiBuddhistEra.BEFORE_BE;
    }

    @Override
    public ChronoLocalDate plus(ChronoPeriod period) {
        return new ThaiBuddhistDate(period.addTo(isoDate, ThaiBuddhistChronology.INSTANCE));
    }

    private int getYear() {
        return isoDate.getYear() + YEARS_DIFFERENCE;
    }

    @Override
    public String toString() {
        return String.format("%d-%02d-%02d", getYear(), isoDate.getMonthValue(), isoDate.getDayOfMonth());
    }
}

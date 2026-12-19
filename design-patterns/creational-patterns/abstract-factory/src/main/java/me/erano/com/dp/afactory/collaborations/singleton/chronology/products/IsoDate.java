package me.erano.com.dp.afactory.collaborations.singleton.chronology.products;

import java.time.LocalDate;

import me.erano.com.dp.afactory.collaborations.singleton.chronology.factories.IsoChronology;

// ConcreteProduct (Iso ailesi) -> gerçekte java.time.LocalDate'in kendisi
public final class IsoDate implements ChronoLocalDate {

    private final LocalDate isoDate;

    public IsoDate(LocalDate isoDate) {
        this.isoDate = isoDate;
    }

    @Override
    public Era getEra() {
        return isoDate.getYear() >= 1 ? IsoEra.CE : IsoEra.BCE;
    }

    @Override
    public ChronoLocalDate plus(ChronoPeriod period) {
        return new IsoDate(period.addTo(isoDate, IsoChronology.INSTANCE));
    }

    @Override
    public String toString() {
        return isoDate.toString();
    }
}

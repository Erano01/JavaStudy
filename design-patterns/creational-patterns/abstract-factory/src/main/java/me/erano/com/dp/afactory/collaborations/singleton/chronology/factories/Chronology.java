package me.erano.com.dp.afactory.collaborations.singleton.chronology.factories;

import java.time.LocalDate;

import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.ChronoLocalDate;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.ChronoPeriod;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.Era;

// AbstractFactory -> java.time.chrono.Chronology (takvim sistemi)
// Her takvimin tek bir factory örneği vardır: IsoChronology.INSTANCE, ThaiBuddhistChronology.INSTANCE
//
// Enum'dan farkı: interface olduğu için dışarıdan yeni takvim eklenebilir.
public interface Chronology {

    ChronoLocalDate date(int year, int month, int dayOfMonth);

    // Aynı günün bu takvimdeki karşılığı. Gerçekte parametre TemporalAccessor'dır.
    ChronoLocalDate date(LocalDate isoDate);

    Era eraOf(int eraValue);

    ChronoPeriod period(int years, int months, int days);
}

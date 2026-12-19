package me.erano.com.dp.afactory.collaborations.singleton.chronology.products;

// AbstractProduct -> java.time.chrono.ChronoLocalDate
public interface ChronoLocalDate {

    Era getEra();

    // Period aynı takvimden değilse DateTimeException fırlatır.
    ChronoLocalDate plus(ChronoPeriod period);
}

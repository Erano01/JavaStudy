package me.erano.com.dp.afactory.collaborations.singleton.chronology.products;

import java.time.DateTimeException;
import java.time.LocalDate;

import me.erano.com.dp.afactory.collaborations.singleton.chronology.factories.Chronology;

// Product -> java.time.chrono.ChronoPeriod
// Sınıfı her ailede aynıdır, hangi aileye ait olduğunu içindeki Chronology belirler.
public final class ChronoPeriod {

    private final Chronology chronology;
    private final int years;
    private final int months;
    private final int days;

    public ChronoPeriod(Chronology chronology, int years, int months, int days) {
        this.chronology = chronology;
        this.years = years;
        this.months = months;
        this.days = days;
    }

    // Aile uyumu burada denetlenir: "1 ay" her takvimde aynı uzunlukta değildir.
    // Her takvimin tek örneği olduğu için == yeterlidir.
    LocalDate addTo(LocalDate isoDate, Chronology expected) {
        if (chronology != expected) {
            throw new DateTimeException("Chronology mismatch, expected: " + expected + ", actual: " + chronology);
        }
        return isoDate.plusYears(years).plusMonths(months).plusDays(days);
    }
}

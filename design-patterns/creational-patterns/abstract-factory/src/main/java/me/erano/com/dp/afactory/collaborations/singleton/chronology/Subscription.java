package me.erano.com.dp.afactory.collaborations.singleton.chronology;

import java.time.LocalDate;

import me.erano.com.dp.afactory.collaborations.singleton.chronology.factories.Chronology;
import me.erano.com.dp.afactory.collaborations.singleton.chronology.products.ChronoLocalDate;

// Client -> aboneliğin yenileme tarihini kullanıcının takviminde gösterir.
// Hangi takvimle çalıştığını bilmez. Tarih ve period aynı factory'den geldiği için hep uyumludur.
public class Subscription {

    private final Chronology chronology;

    public Subscription(Chronology chronology) {
        this.chronology = chronology;
    }

    public void printRenewal(LocalDate start) {
        ChronoLocalDate startDate = chronology.date(start);
        ChronoLocalDate renewalDate = startDate.plus(chronology.period(0, 1, 0));
        System.out.println(chronology + ": " + startDate + " -> " + renewalDate + " " + renewalDate.getEra());
    }
}

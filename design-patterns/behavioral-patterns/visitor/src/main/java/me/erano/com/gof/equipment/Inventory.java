package me.erano.com.gof.equipment;

import java.util.Map;
import java.util.TreeMap;

// Kitap bu sınıfı tanımlamıyor: her ekipman türünden kaç adet olduğunu tutar
public class Inventory {

    private final Map<String, Integer> counts = new TreeMap<>();

    public void accumulate(Equipment equipment) {
        counts.merge(equipment.getClass().getSimpleName(), 1, Integer::sum);
    }

    @Override
    public String toString() {
        return counts.toString();
    }
}

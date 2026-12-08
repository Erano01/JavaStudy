package me.erano.com.gof.chart;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

// ConcreteSubject -> a, b, c yüzdelerini tutar, nasıl gösterildiklerini bilmez
public class ApplicationData extends Subject {

    private Map<String, Integer> percentages = new LinkedHashMap<>();

    public Map<String, Integer> getPercentages() {
        return Collections.unmodifiableMap(percentages);
    }

    public void setPercentages(int a, int b, int c) {
        if (a + b + c != 100) {
            throw new IllegalArgumentException("Yüzdelerin toplamı 100 olmalı");
        }
        Map<String, Integer> changed = new LinkedHashMap<>();
        changed.put("a", a);
        changed.put("b", b);
        changed.put("c", c);
        percentages = changed;
        notifyObservers();
    }
}

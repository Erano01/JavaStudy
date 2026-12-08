package me.erano.com.gof.equipment;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Iterator;

// Component
public abstract class Equipment {

    private final String name;

    protected Equipment(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract int power(); // watt

    public abstract BigDecimal netPrice();

    public abstract BigDecimal discountPrice();

    // Parça yönetimi: yapraklar desteklemez, CompositeEquipment override eder
    public void add(Equipment equipment) {
        throw new UnsupportedOperationException(name + " parça içeremez");
    }

    public void remove(Equipment equipment) {
        throw new UnsupportedOperationException(name + " parça içeremez");
    }

    // Kitaptaki NullIterator'ın karşılığı: yaprakların gezilecek parçası yoktur
    public Iterator<Equipment> createIterator() {
        return Collections.emptyIterator();
    }
}

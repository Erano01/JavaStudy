package me.erano.com.gof.equipment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Composite -> değerlerini parçalarının toplamından hesaplar
public abstract class CompositeEquipment extends Equipment {

    private final List<Equipment> equipment = new ArrayList<>();

    protected CompositeEquipment(String name) {
        super(name);
    }

    @Override
    public int power() {
        int total = 0;
        for (Iterator<Equipment> i = createIterator(); i.hasNext(); ) {
            total += i.next().power();
        }
        return total;
    }

    @Override
    public BigDecimal netPrice() {
        BigDecimal total = BigDecimal.ZERO;
        for (Iterator<Equipment> i = createIterator(); i.hasNext(); ) {
            total = total.add(i.next().netPrice());
        }
        return total;
    }

    @Override
    public BigDecimal discountPrice() {
        BigDecimal total = BigDecimal.ZERO;
        for (Iterator<Equipment> i = createIterator(); i.hasNext(); ) {
            total = total.add(i.next().discountPrice());
        }
        return total;
    }

    @Override
    public void add(Equipment part) {
        equipment.add(part);
    }

    @Override
    public void remove(Equipment part) {
        equipment.remove(part);
    }

    @Override
    public Iterator<Equipment> createIterator() {
        return equipment.iterator();
    }
}

package me.erano.com.gof.equipment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Başka ekipmanlar içeren ekipmanların üst sınıfı (Composite pattern)
// Fiyatlar yalnızca ekipmanın kendisine aittir. Parçaları accept() gezdiği için,
// parça fiyatları buraya da eklenseydi PricingVisitor onları iki kez sayardı.
public abstract class CompositeEquipment extends Equipment {

    private final List<Equipment> parts = new ArrayList<>();

    protected CompositeEquipment(String name, int power, BigDecimal netPrice, BigDecimal discountPrice) {
        super(name, power, netPrice, discountPrice);
    }

    public void add(Equipment equipment) {
        parts.add(equipment);
    }

    public void remove(Equipment equipment) {
        parts.remove(equipment);
    }

    public List<Equipment> getParts() {
        return Collections.unmodifiableList(parts);
    }
}

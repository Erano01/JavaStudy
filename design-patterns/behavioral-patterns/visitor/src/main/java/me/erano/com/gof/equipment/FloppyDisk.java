package me.erano.com.gof.equipment;

import java.math.BigDecimal;

// ConcreteElement (yaprak)
public class FloppyDisk extends Equipment {

    public FloppyDisk(String name, int power, BigDecimal netPrice, BigDecimal discountPrice) {
        super(name, power, netPrice, discountPrice);
    }

    @Override
    public void accept(EquipmentVisitor visitor) {
        visitor.visitFloppyDisk(this);
    }
}

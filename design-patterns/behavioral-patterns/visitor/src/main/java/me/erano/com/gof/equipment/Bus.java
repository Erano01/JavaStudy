package me.erano.com.gof.equipment;

import java.math.BigDecimal;

// ConcreteElement (composite)
public class Bus extends CompositeEquipment {

    public Bus(String name, int power, BigDecimal netPrice, BigDecimal discountPrice) {
        super(name, power, netPrice, discountPrice);
    }

    // Dolaşma sorumluluğu nesne yapısında: önce parçalar, sonra kendisi
    @Override
    public void accept(EquipmentVisitor visitor) {
        for (Equipment part : getParts()) {
            part.accept(visitor);
        }
        visitor.visitBus(this);
    }
}

package me.erano.com.gof.equipment;

import java.math.BigDecimal;

// ConcreteElement (composite)
public class Chassis extends CompositeEquipment {

    public Chassis(String name, int power, BigDecimal netPrice, BigDecimal discountPrice) {
        super(name, power, netPrice, discountPrice);
    }

    // Dolaşma sorumluluğu nesne yapısında: önce parçalar, sonra kendisi
    @Override
    public void accept(EquipmentVisitor visitor) {
        for (Equipment part : getParts()) {
            part.accept(visitor);
        }
        visitor.visitChassis(this);
    }
}

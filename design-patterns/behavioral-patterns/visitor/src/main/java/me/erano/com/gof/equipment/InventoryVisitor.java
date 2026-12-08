package me.erano.com.gof.equipment;

// ConcreteVisitor -> envanter çıkarır
public class InventoryVisitor extends EquipmentVisitor {

    private final Inventory inventory = new Inventory();

    @Override
    public void visitFloppyDisk(FloppyDisk e) {
        inventory.accumulate(e);
    }

    @Override
    public void visitCard(Card e) {
        inventory.accumulate(e);
    }

    @Override
    public void visitChassis(Chassis e) {
        inventory.accumulate(e);
    }

    @Override
    public void visitBus(Bus e) {
        inventory.accumulate(e);
    }

    public Inventory getInventory() {
        return inventory;
    }
}

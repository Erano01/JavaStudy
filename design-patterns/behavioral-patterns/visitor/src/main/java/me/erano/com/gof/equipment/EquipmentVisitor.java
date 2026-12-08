package me.erano.com.gof.equipment;

// Visitor -> kitaptaki gibi tüm operasyonlar varsayılan olarak hiçbir şey yapmaz
public abstract class EquipmentVisitor {

    public void visitFloppyDisk(FloppyDisk e) {
    }

    public void visitCard(Card e) {
    }

    public void visitChassis(Chassis e) {
    }

    public void visitBus(Bus e) {
    }
}

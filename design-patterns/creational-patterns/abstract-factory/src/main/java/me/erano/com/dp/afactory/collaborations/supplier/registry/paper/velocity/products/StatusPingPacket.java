package me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products;

// ConcreteProduct (STATUS ailesi) -> sunucu listesindeki gecikme ölçümü
public class StatusPingPacket implements MinecraftPacket {

    private String randomId;

    @Override
    public void decode(String data) {
        this.randomId = data;
    }

    @Override
    public String toString() {
        return "StatusPingPacket(randomId=" + randomId + ")";
    }
}

package me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products;

// ConcreteProduct (STATUS ailesi) -> sunucu listesi bilgi istiyor
// Alanı olmadığı için tek örneği paylaşılır.
public final class StatusRequestPacket implements MinecraftPacket {

    public static final StatusRequestPacket INSTANCE = new StatusRequestPacket();

    private StatusRequestPacket() {
    }

    @Override
    public void decode(String data) {
        // Okunacak veri yok.
    }

    @Override
    public String toString() {
        return "StatusRequestPacket";
    }
}

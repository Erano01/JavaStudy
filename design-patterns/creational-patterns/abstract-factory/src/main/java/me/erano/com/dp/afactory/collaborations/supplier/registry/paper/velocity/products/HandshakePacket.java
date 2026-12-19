package me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products;

// ConcreteProduct (HANDSHAKE ailesi) -> bağlantının ilk paketi, sonraki aşamayı söyler
public class HandshakePacket implements MinecraftPacket {

    private String nextState;

    @Override
    public void decode(String data) {
        this.nextState = data;
    }

    @Override
    public String toString() {
        return "HandshakePacket(nextState=" + nextState + ")";
    }
}

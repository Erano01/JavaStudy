package me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products;

// ConcreteProduct (LOGIN ailesi) -> şifreleme anahtarı
public class EncryptionResponsePacket implements MinecraftPacket {

    private String sharedSecret;

    @Override
    public void decode(String data) {
        this.sharedSecret = data;
    }

    @Override
    public String toString() {
        return "EncryptionResponsePacket(sharedSecret=" + sharedSecret + ")";
    }
}

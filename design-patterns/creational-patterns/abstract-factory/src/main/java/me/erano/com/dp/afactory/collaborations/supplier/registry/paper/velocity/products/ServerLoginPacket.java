package me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products;

// ConcreteProduct (LOGIN ailesi) -> oyuncu giriş yapmak istiyor
public class ServerLoginPacket implements MinecraftPacket {

    private String username;

    @Override
    public void decode(String data) {
        this.username = data;
    }

    @Override
    public String toString() {
        return "ServerLoginPacket(username=" + username + ")";
    }
}

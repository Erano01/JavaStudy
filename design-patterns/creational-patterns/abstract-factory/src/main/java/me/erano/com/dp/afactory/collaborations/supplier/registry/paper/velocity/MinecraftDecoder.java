package me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity;

import me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.factories.StateRegistry;
import me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products.MinecraftPacket;

// Client -> com.velocitypowered.proxy.protocol.netty.MinecraftDecoder
// Ağdan gelen veriyi pakete çevirir. Hangi paket sınıflarının var olduğunu bilmez.
public class MinecraftDecoder {

    private StateRegistry state = StateRegistry.HANDSHAKE;

    // Bağlantı yeni aşamaya geçince aile runtime'da değişir.
    public void setState(StateRegistry state) {
        this.state = state;
    }

    // Paket tanınmıyorsa null döner. Velocity böyle paketleri çözmeden olduğu gibi iletir.
    public MinecraftPacket decode(int packetId, String data) {
        MinecraftPacket packet = state.createPacket(packetId);
        if (packet != null) {
            packet.decode(data);
        }
        return packet;
    }
}

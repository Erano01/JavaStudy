package me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products;

// AbstractProduct -> com.velocitypowered.proxy.protocol.MinecraftPacket
// Paket önce boş yaratılır, alanları sonra ağdan gelen veriyle doldurulur.
// Constructor'lar bu yüzden parametresizdir ve hepsi Supplier olarak kaydedilebilir.
public interface MinecraftPacket {

    // Gerçekte parametre Netty'nin ByteBuf'ıdır.
    void decode(String data);
}

package me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.factories;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products.EncryptionResponsePacket;
import me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products.HandshakePacket;
import me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products.MinecraftPacket;
import me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products.ServerLoginPacket;
import me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products.StatusPingPacket;
import me.erano.com.dp.afactory.collaborations.supplier.registry.paper.velocity.products.StatusRequestPacket;

// com.velocitypowered.proxy.protocol.StateRegistry
// Her sabit, bağlantının bir aşamasıdır ve kendi Supplier registry'sini tutar.
// Aynı id her aşamada farklı pakete karşılık gelir: 0x00 -> Handshake, StatusRequest veya ServerLogin.
//
// Neden alan değil Map: paket çeşidi çok, hepsinin ortak tipi var ve anahtar ağdan sayı olarak gelir.
// Bedeli: kayıtlı olmayan id derlemede değil, runtime'da anlaşılır.
//
// Dikkat: aileler Motif / PM gibi birbirinin alternatifi değil, aynı bağlantının ardışık aşamalarıdır.
// Yani ders kitabındaki Abstract Factory'den çok, aile başına bir make(kind) registry'sidir.
//
// Not: Velocity'de registry ayrıca yöne (serverbound / clientbound) ve protokol sürümüne göre ayrılır.
// Burada sadece oyuncudan gelen (serverbound) paketler var.
public enum StateRegistry {

    HANDSHAKE {
        {
            register(0x00, HandshakePacket::new);
        }
    },

    STATUS {
        {
            // Supplier her zaman yeni nesne yaratmak zorunda değildir.
            register(0x00, () -> StatusRequestPacket.INSTANCE);
            register(0x01, StatusPingPacket::new);
        }
    },

    LOGIN {
        {
            register(0x00, ServerLoginPacket::new);
            register(0x01, EncryptionResponsePacket::new);
        }
    };

    private final Map<Integer, Supplier<? extends MinecraftPacket>> packetIdToSupplier = new HashMap<>();

    void register(int id, Supplier<? extends MinecraftPacket> packetSupplier) {
        if (packetIdToSupplier.putIfAbsent(id, packetSupplier) != null) {
            throw new IllegalArgumentException("Packet id already registered: " + id);
        }
    }

    // make(kind): kind = paket id'si. Id kayıtlı değilse null döner.
    public MinecraftPacket createPacket(int id) {
        Supplier<? extends MinecraftPacket> supplier = packetIdToSupplier.get(id);
        return supplier == null ? null : supplier.get();
    }
}

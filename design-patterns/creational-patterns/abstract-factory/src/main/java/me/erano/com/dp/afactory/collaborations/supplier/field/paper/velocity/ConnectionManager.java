package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity;

import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.factories.TransportType;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.ServerSocketChannel;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.SocketChannel;

// Client -> com.velocitypowered.proxy.network.ConnectionManager
// Hangi transport ile çalıştığını bilmez.
public class ConnectionManager {

    private final TransportType transportType;
    private final EventLoopGroup eventLoopGroup;

    public ConnectionManager(TransportType transportType) {
        this.transportType = transportType;
        this.eventLoopGroup = transportType.createEventLoopGroup();
    }

    // Oyuncuların bağlanacağı portu açar.
    public void bind(int port) {
        ServerSocketChannel channel = transportType.createServerSocketChannel();
        eventLoopGroup.register(channel);
        channel.bind(port);
    }

    // Arkadaki Minecraft sunucusuna bağlanır. Her bağlantı için yeni bir channel gerekir.
    public void connect(String address) {
        SocketChannel channel = transportType.createSocketChannel();
        eventLoopGroup.register(channel);
        channel.connect(address);
    }
}

package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.factories;

import java.util.function.Supplier;

import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.EventLoopGroup;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.EpollIoHandler;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.EpollServerSocketChannel;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.EpollSocketChannel;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.IoHandler;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.NioIoHandler;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.NioServerSocketChannel;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.NioSocketChannel;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.ServerSocketChannel;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.SocketChannel;

// com.velocitypowered.proxy.network.TransportType
// Tek factory sınıfı: aileyi subclass değil, constructor'a verilen Supplier'lar belirler.
// Prototype'tan farkı: hazır bir nesne kopyalanmaz, saklanan fonksiyon her çağrıda yeni nesne yaratır.
//
// Dikkat: constructor sadece tipleri denetler, aile uyumunu denetlemez (Nio channel + Epoll handler derlenir).
// Uyum, ailenin tanımlandığı tek yerde (aşağıdaki sabitler) sağlanır.
//
// Not: Velocity'de bu bir enum'dur ve channel'lar için Supplier yerine Netty'nin ChannelFactory'si kullanılır.
// Burada class olduğu için dışarıdan yeni aile eklenebilir.
public final class TransportType {

    public static final TransportType NIO = new TransportType("NIO",
            NioServerSocketChannel::new, NioSocketChannel::new, NioIoHandler::new);

    public static final TransportType EPOLL = new TransportType("epoll",
            EpollServerSocketChannel::new, EpollSocketChannel::new, EpollIoHandler::new);

    private final String name;
    private final Supplier<? extends ServerSocketChannel> serverSocketChannelSupplier;
    private final Supplier<? extends SocketChannel> socketChannelSupplier;
    private final Supplier<? extends IoHandler> ioHandlerSupplier;

    public TransportType(String name,
            Supplier<? extends ServerSocketChannel> serverSocketChannelSupplier,
            Supplier<? extends SocketChannel> socketChannelSupplier,
            Supplier<? extends IoHandler> ioHandlerSupplier) {
        this.name = name;
        this.serverSocketChannelSupplier = serverSocketChannelSupplier;
        this.socketChannelSupplier = socketChannelSupplier;
        this.ioHandlerSupplier = ioHandlerSupplier;
    }

    public ServerSocketChannel createServerSocketChannel() {
        return serverSocketChannelSupplier.get();
    }

    public SocketChannel createSocketChannel() {
        return socketChannelSupplier.get();
    }

    public EventLoopGroup createEventLoopGroup() {
        return new EventLoopGroup(ioHandlerSupplier.get());
    }

    // Aile runtime'da platforma göre seçilir. Gerçekte Epoll.isAvailable() ile denetlenir.
    public static TransportType bestType() {
        return System.getProperty("os.name").startsWith("Linux") ? EPOLL : NIO;
    }

    @Override
    public String toString() {
        return name;
    }
}

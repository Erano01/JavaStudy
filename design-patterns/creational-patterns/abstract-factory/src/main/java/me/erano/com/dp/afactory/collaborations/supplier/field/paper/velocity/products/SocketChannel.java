package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products;

// AbstractProduct -> io.netty.channel.socket.SocketChannel
// Proxy'den arkadaki Minecraft sunucusuna bağlanır.
public interface SocketChannel extends Channel {

    void connect(String address);
}

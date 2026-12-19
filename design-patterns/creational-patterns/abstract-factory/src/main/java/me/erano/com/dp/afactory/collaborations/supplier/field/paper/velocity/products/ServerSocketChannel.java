package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products;

// AbstractProduct -> io.netty.channel.socket.ServerSocketChannel
// Oyunculardan gelen bağlantıları kabul eder.
public interface ServerSocketChannel extends Channel {

    void bind(int port);
}

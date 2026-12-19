package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products;

// ConcreteProduct (EPOLL ailesi) -> Linux'un epoll sistem çağrıları, sadece Linux'ta çalışır.
public class EpollIoHandler implements IoHandler {

    @Override
    public boolean isCompatible(Channel channel) {
        return channel instanceof EpollServerSocketChannel || channel instanceof EpollSocketChannel;
    }
}

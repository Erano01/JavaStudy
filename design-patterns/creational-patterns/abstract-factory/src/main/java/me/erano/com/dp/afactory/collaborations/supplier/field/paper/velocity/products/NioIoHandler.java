package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products;

// ConcreteProduct (NIO ailesi) -> java.nio Selector, her işletim sisteminde çalışır.
public class NioIoHandler implements IoHandler {

    @Override
    public boolean isCompatible(Channel channel) {
        return channel instanceof NioServerSocketChannel || channel instanceof NioSocketChannel;
    }
}

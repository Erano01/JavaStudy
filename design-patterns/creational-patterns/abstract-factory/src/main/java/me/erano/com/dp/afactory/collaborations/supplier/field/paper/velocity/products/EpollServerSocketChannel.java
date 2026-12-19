package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products;

// ConcreteProduct (EPOLL ailesi)
public class EpollServerSocketChannel implements ServerSocketChannel {

    @Override
    public void bind(int port) {
        System.out.println("[epoll] listening on port " + port);
    }
}

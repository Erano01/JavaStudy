package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products;

// ConcreteProduct (EPOLL ailesi)
public class EpollSocketChannel implements SocketChannel {

    @Override
    public void connect(String address) {
        System.out.println("[epoll] connected to " + address);
    }
}

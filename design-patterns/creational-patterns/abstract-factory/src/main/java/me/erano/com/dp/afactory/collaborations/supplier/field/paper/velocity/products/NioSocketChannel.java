package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products;

// ConcreteProduct (NIO ailesi)
public class NioSocketChannel implements SocketChannel {

    @Override
    public void connect(String address) {
        System.out.println("[Selector] connected to " + address);
    }
}

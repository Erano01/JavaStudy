package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products;

// ConcreteProduct (NIO ailesi)
public class NioServerSocketChannel implements ServerSocketChannel {

    @Override
    public void bind(int port) {
        System.out.println("[Selector] listening on port " + port);
    }
}

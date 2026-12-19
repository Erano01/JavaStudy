package me.erano.com.dp.afactory.competitions.dicontainer.spring.products;

// ConcreteProduct (local ailesi)
public class InMemoryMessageQueue implements MessageQueue {

    @Override
    public void send(String message) {
        System.out.println("[in-memory] " + message);
    }
}

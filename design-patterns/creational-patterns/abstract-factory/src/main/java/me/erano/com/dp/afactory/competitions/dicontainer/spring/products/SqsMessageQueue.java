package me.erano.com.dp.afactory.competitions.dicontainer.spring.products;

// ConcreteProduct (AWS ailesi)
public class SqsMessageQueue implements MessageQueue {

    @Override
    public void send(String message) {
        System.out.println("[SQS] " + message);
    }
}

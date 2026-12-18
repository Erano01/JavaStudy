package me.erano.com.dp.afactory.inheritance.jms.products;

// AbstractProduct -> jakarta.jms.MessageProducer
public interface MessageProducer {

    void send(TextMessage message);
}

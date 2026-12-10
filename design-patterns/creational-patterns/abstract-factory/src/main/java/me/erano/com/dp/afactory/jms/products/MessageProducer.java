package me.erano.com.dp.afactory.jms.products;

// AbstractProduct -> jakarta.jms.MessageProducer
public interface MessageProducer {

    void send(TextMessage message);
}

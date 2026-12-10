package me.erano.com.jms.products;

// AbstractProduct -> jakarta.jms.MessageProducer
public interface MessageProducer {

    void send(TextMessage message);
}

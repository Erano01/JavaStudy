package me.erano.com.dp.af.jms.products;

// AbstractProduct -> jakarta.jms.MessageProducer
public interface MessageProducer {

    void send(TextMessage message);
}

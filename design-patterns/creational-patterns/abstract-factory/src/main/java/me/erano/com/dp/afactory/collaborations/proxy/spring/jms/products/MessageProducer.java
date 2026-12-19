package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products;

// AbstractProduct -> jakarta.jms.MessageProducer
public interface MessageProducer {

    void send(TextMessage message);
}

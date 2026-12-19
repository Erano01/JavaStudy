package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MessageConsumer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MessageProducer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.Queue;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.TextMessage;

// AbstractFactory -> jakarta.jms.Session
// JMS'te Session, o mesajlaşma sağlayıcısına (ActiveMQ, IBM MQ, Artemis...) ait ürün ailesini yaratır:
// Queue/Topic, mesajlar, producer ve consumer.
// Client (ör. Spring JmsTemplate) sadece bu arayüzü bilir, hangi broker'ın çalıştığını bilmez.
public interface Session extends AutoCloseable {

    Queue createQueue(String queueName);

    TextMessage createTextMessage(String text);

    MessageProducer createProducer(Queue queue);

    MessageConsumer createConsumer(Queue queue);

    @Override
    void close();
}

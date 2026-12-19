package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories;

import java.util.Deque;
import java.util.Map;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.ActiveMQMessageConsumer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.ActiveMQMessageProducer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.ActiveMQQueue;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.ActiveMQTextMessage;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MessageConsumer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MessageProducer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.Queue;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.TextMessage;

// ConcreteFactory -> org.apache.activemq.ActiveMQSession (ActiveMQ Classic, OpenWire protokolü)
public class ActiveMQSession implements Session {

    // Simülasyon: broker'daki kuyruklar
    private final Map<String, Deque<TextMessage>> broker;

    public ActiveMQSession(Map<String, Deque<TextMessage>> broker) {
        this.broker = broker;
    }

    @Override
    public Queue createQueue(String queueName) {
        return new ActiveMQQueue(queueName);
    }

    @Override
    public TextMessage createTextMessage(String text) {
        return new ActiveMQTextMessage(text);
    }

    @Override
    public MessageProducer createProducer(Queue queue) {
        return new ActiveMQMessageProducer(queue, broker);
    }

    @Override
    public MessageConsumer createConsumer(Queue queue) {
        return new ActiveMQMessageConsumer(queue, broker);
    }

    @Override
    public void close() {
        System.out.println("[ActiveMQ] session closed");
    }
}

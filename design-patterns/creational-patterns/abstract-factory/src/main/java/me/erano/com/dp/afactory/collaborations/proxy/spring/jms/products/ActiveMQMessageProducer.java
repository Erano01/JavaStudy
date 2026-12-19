package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

// ConcreteProduct -> org.apache.activemq.ActiveMQMessageProducer
// ActiveMQ Classic mesaj ID'si: "ID:" + producer ID'si + ":" + sıra numarası
public class ActiveMQMessageProducer implements MessageProducer {

    private static final String PRODUCER_ID = "localhost-40123-1765353600000-1:1:1:1";

    private final Queue queue;
    private final Map<String, Deque<TextMessage>> broker;
    private long sequence;

    public ActiveMQMessageProducer(Queue queue, Map<String, Deque<TextMessage>> broker) {
        this.queue = queue;
        this.broker = broker;
    }

    @Override
    public void send(TextMessage message) {
        message.setJMSMessageID("ID:" + PRODUCER_ID + ":" + (++sequence));
        broker.computeIfAbsent(queue.getQueueName(), k -> new ArrayDeque<>()).add(message);
        System.out.println("[ActiveMQ] OpenWire send -> " + queue + " " + message.getJMSMessageID());
    }
}

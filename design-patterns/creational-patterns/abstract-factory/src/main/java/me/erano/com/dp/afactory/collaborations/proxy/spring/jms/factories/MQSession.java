package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories;

import java.util.Deque;
import java.util.Map;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MQMessageConsumer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MQMessageProducer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MQQueue;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MQTextMessage;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MessageConsumer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MessageProducer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.Queue;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.TextMessage;

// ConcreteFactory -> com.ibm.mq.jms.MQSession (IBM MQ)
public class MQSession implements Session {

    private final String queueManager;
    // Simülasyon: queue manager'daki kuyruklar
    private final Map<String, Deque<TextMessage>> broker;

    public MQSession(String queueManager, Map<String, Deque<TextMessage>> broker) {
        this.queueManager = queueManager;
        this.broker = broker;
    }

    @Override
    public Queue createQueue(String queueName) {
        return new MQQueue(queueName);
    }

    @Override
    public TextMessage createTextMessage(String text) {
        return new MQTextMessage(text);
    }

    @Override
    public MessageProducer createProducer(Queue queue) {
        return new MQMessageProducer(queue, queueManager, broker);
    }

    @Override
    public MessageConsumer createConsumer(Queue queue) {
        return new MQMessageConsumer(queue, queueManager, broker);
    }

    @Override
    public void close() {
        System.out.println("[IBM MQ] session closed");
    }
}

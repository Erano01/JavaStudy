package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products;

import java.util.Deque;
import java.util.Map;

// ConcreteProduct -> org.apache.activemq.ActiveMQMessageConsumer
public class ActiveMQMessageConsumer implements MessageConsumer {

    private final Queue queue;
    private final Map<String, Deque<TextMessage>> broker;

    public ActiveMQMessageConsumer(Queue queue, Map<String, Deque<TextMessage>> broker) {
        this.queue = queue;
        this.broker = broker;
    }

    @Override
    public TextMessage receive() {
        Deque<TextMessage> messages = broker.get(queue.getQueueName());
        TextMessage message = messages == null ? null : messages.poll();
        if (message != null) {
            System.out.println("[ActiveMQ] OpenWire receive <- " + queue + " " + message.getJMSMessageID());
        }
        return message;
    }
}

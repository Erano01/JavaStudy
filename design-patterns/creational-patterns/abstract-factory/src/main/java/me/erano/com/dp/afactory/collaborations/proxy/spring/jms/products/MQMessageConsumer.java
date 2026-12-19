package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products;

import java.util.Deque;
import java.util.Map;

// ConcreteProduct -> com.ibm.mq.jms.MQMessageConsumer (alım MQGET çağrısı ile yapılır)
public class MQMessageConsumer implements MessageConsumer {

    private final Queue queue;
    private final String queueManager;
    private final Map<String, Deque<TextMessage>> broker;

    public MQMessageConsumer(Queue queue, String queueManager, Map<String, Deque<TextMessage>> broker) {
        this.queue = queue;
        this.queueManager = queueManager;
        this.broker = broker;
    }

    @Override
    public TextMessage receive() {
        Deque<TextMessage> messages = broker.get(queue.getQueueName());
        TextMessage message = messages == null ? null : messages.poll();
        if (message != null) {
            System.out.println("[IBM MQ] MQGET " + queueManager + " <- " + queue + " " + message.getJMSMessageID());
        }
        return message;
    }
}

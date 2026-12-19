package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

// ConcreteProduct -> com.ibm.mq.jms.MQMessageProducer
// IBM MQ mesaj ID'si 24 byte'tır: "AMQ " + 12 byte queue manager adı + 8 byte benzersiz değer (hex olarak).
// Gönderim, queue manager'a MQPUT çağrısı ile yapılır.
public class MQMessageProducer implements MessageProducer {

    private final Queue queue;
    private final String queueManager;
    private final Map<String, Deque<TextMessage>> broker;
    private long sequence;

    public MQMessageProducer(Queue queue, String queueManager, Map<String, Deque<TextMessage>> broker) {
        this.queue = queue;
        this.queueManager = queueManager;
        this.broker = broker;
    }

    @Override
    public void send(TextMessage message) {
        message.setJMSMessageID("ID:" + toHex("AMQ ") + toHex(padRight(queueManager, 12)) + String.format("%016x", ++sequence));
        broker.computeIfAbsent(queue.getQueueName(), k -> new ArrayDeque<>()).add(message);
        System.out.println("[IBM MQ] MQPUT " + queueManager + " -> " + queue + " " + message.getJMSMessageID());
    }

    private static String padRight(String value, int length) {
        StringBuilder sb = new StringBuilder(value);
        while (sb.length() < length) {
            sb.append(' ');
        }
        return sb.substring(0, length);
    }

    private static String toHex(String value) {
        StringBuilder sb = new StringBuilder();
        for (char c : value.toCharArray()) {
            sb.append(String.format("%02x", (int) c));
        }
        return sb.toString();
    }
}

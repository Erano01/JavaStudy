package me.erano.com.dp.afactory.collaborations.proxy.spring.jms;

import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories.MQSession;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories.Session;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.TextMessage;

// com.ibm.mq.jms.MQConnectionFactory -> IBM MQ ailesinin Session'larını (ConcreteFactory) yaratır.
public class MQConnectionFactory implements ConnectionFactory {

    private final String queueManager;
    private final Map<String, Deque<TextMessage>> broker = new HashMap<>(); // simülasyon

    public MQConnectionFactory(String queueManager) {
        this.queueManager = queueManager;
    }

    @Override
    public Session createSession() {
        System.out.println("[IBM MQ] session opened on queue manager " + queueManager);
        return new MQSession(queueManager, broker);
    }
}

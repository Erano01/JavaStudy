package me.erano.com.dp.afactory.collaborations.proxy.spring.jms;

import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories.ActiveMQSession;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories.Session;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.TextMessage;

// org.apache.activemq.ActiveMQConnectionFactory -> ActiveMQ ailesinin Session'larını (ConcreteFactory) yaratır.
public class ActiveMQConnectionFactory implements ConnectionFactory {

    private final String brokerUrl;
    private final Map<String, Deque<TextMessage>> broker = new HashMap<>(); // simülasyon

    public ActiveMQConnectionFactory(String brokerUrl) {
        this.brokerUrl = brokerUrl;
    }

    @Override
    public Session createSession() {
        System.out.println("[ActiveMQ] session opened on " + brokerUrl);
        return new ActiveMQSession(broker);
    }
}

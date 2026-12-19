package me.erano.com.dp.afactory.collaborations.proxy.spring.jms;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories.Session;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MessageConsumer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MessageProducer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.Queue;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.TextMessage;

// Client -> Spring JmsTemplate'in yaptığı iş (convertAndSend / receiveAndConvert)
// Sadece AbstractFactory (Session) ve AbstractProduct'ları (Queue, TextMessage, MessageProducer, MessageConsumer) bilir.
// Queue, mesaj, producer ve consumer hep aynı Session'dan geldiği için aynı sağlayıcının ailesindendir.
public class OrderMessaging {

    private static final String ORDERS = "orders";

    private final ConnectionFactory connectionFactory;

    public OrderMessaging(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    public void send(String orderJson) {
        try (Session session = connectionFactory.createSession()) {
            Queue queue = session.createQueue(ORDERS);
            MessageProducer producer = session.createProducer(queue);
            producer.send(session.createTextMessage(orderJson));
        }
    }

    public String receive() {
        try (Session session = connectionFactory.createSession()) {
            Queue queue = session.createQueue(ORDERS);
            MessageConsumer consumer = session.createConsumer(queue);
            TextMessage message = consumer.receive();
            return message == null ? null : message.getText();
        }
    }
}

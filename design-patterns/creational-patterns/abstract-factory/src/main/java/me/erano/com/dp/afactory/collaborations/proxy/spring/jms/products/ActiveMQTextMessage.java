package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products;

// ConcreteProduct -> org.apache.activemq.command.ActiveMQTextMessage
public class ActiveMQTextMessage implements TextMessage {

    private final String text;
    private String messageId;

    public ActiveMQTextMessage(String text) {
        this.text = text;
    }

    @Override
    public String getText() {
        return text;
    }

    @Override
    public String getJMSMessageID() {
        return messageId;
    }

    @Override
    public void setJMSMessageID(String id) {
        this.messageId = id;
    }
}

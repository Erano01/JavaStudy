package me.erano.com.dp.afactory.classic.jakarta.jms.products;

// ConcreteProduct -> com.ibm.jms.JMSTextMessage
public class MQTextMessage implements TextMessage {

    private final String text;
    private String messageId;

    public MQTextMessage(String text) {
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

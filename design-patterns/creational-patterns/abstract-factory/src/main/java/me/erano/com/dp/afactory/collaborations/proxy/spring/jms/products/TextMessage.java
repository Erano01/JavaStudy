package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products;

// AbstractProduct -> jakarta.jms.TextMessage
public interface TextMessage {

    String getText();

    // Mesaj ID'sini gönderim sırasında sağlayıcı atar, formatı sağlayıcıya özgüdür.
    String getJMSMessageID();

    void setJMSMessageID(String id);
}

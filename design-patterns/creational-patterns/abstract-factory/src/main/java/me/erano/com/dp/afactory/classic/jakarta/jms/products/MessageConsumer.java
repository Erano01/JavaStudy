package me.erano.com.dp.afactory.classic.jakarta.jms.products;

// AbstractProduct -> jakarta.jms.MessageConsumer
public interface MessageConsumer {

    // Simülasyon: bekleyen mesaj yoksa null döner (gerçekte receiveNoWait()).
    TextMessage receive();
}

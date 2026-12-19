package me.erano.com.dp.afactory.classic.jakarta.jms;

import me.erano.com.dp.afactory.classic.jakarta.jms.factories.Session;

// jakarta.jms.ConnectionFactory'nin sadeleştirilmiş hali.
// Gerçekte: connectionFactory.createConnection().createSession(...)
// Burada Connection adımı atlanıp doğrudan Session (AbstractFactory) yaratılıyor.
// Spring Boot classpath'teki sağlayıcıya göre bu bean'i otomatik oluşturur ve JmsTemplate'e verir.
public interface ConnectionFactory {

    Session createSession();
}

package me.erano.com.dp.afactory.collaborations.proxy.spring.jms;

import java.lang.reflect.Proxy;
import java.util.ArrayDeque;
import java.util.Deque;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories.CachedSessionInvocationHandler;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories.Session;

// org.springframework.jms.connection.CachingConnectionFactory
// Başka bir ConnectionFactory'yi sarar, kapatılan Session'ları saklayıp tekrar verir.
// Gerekçesi: JmsTemplate her mesaj için Session açıp kapatır, cache olmadan bu çok yavaştır.
public class CachingConnectionFactory implements ConnectionFactory {

    private final ConnectionFactory targetConnectionFactory;
    private final Deque<Session> cachedSessions = new ArrayDeque<>();
    private final Deque<Session> targetSessions = new ArrayDeque<>();

    public CachingConnectionFactory(ConnectionFactory targetConnectionFactory) {
        this.targetConnectionFactory = targetConnectionFactory;
    }

    @Override
    public Session createSession() {
        Session cached = cachedSessions.poll();
        if (cached != null) {
            return cached;
        }
        Session target = targetConnectionFactory.createSession();
        targetSessions.add(target);
        return (Session) Proxy.newProxyInstance(
                Session.class.getClassLoader(),
                new Class<?>[] { Session.class },
                new CachedSessionInvocationHandler(target, cachedSessions));
    }

    // Uygulama kapanırken asıl Session'lar gerçekten kapatılır.
    public void destroy() {
        cachedSessions.clear();
        targetSessions.forEach(Session::close);
        targetSessions.clear();
    }
}

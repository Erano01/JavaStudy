package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.factories;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MessageConsumer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.MessageProducer;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products.Queue;

// Proxy (factory) -> CachingConnectionFactory.CachedSessionInvocationHandler
// Session'ın ömrünü yönetir, ayrıca pahalı product'ları (producer, consumer) kuyruk başına bir kez yaratır.
// Yani araya proxy girince createProducer() her çağrıda yeni nesne dönmek zorunda değildir.
public class CachedSessionInvocationHandler implements InvocationHandler {

    private final Session target;
    private final Deque<Session> cachedSessions;
    private final Map<String, MessageProducer> cachedProducers = new HashMap<>();
    private final Map<String, MessageConsumer> cachedConsumers = new HashMap<>();

    public CachedSessionInvocationHandler(Session target, Deque<Session> cachedSessions) {
        this.target = target;
        this.cachedSessions = cachedSessions;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        switch (method.getName()) {
            case "equals":
                return proxy == args[0];
            case "hashCode":
                return System.identityHashCode(proxy);
            case "toString":
                return "Cached JMS Session: " + target;
            case "close":
                // logicalClose: asıl Session açık kalır. İki kez kapatılırsa listeye iki kez eklenmez.
                if (!cachedSessions.contains(proxy)) {
                    cachedSessions.push((Session) proxy);
                }
                return null;
            case "createProducer":
                Queue producerQueue = (Queue) args[0];
                return cachedProducers.computeIfAbsent(producerQueue.getQueueName(),
                        name -> target.createProducer(producerQueue));
            case "createConsumer":
                Queue consumerQueue = (Queue) args[0];
                return cachedConsumers.computeIfAbsent(consumerQueue.getQueueName(),
                        name -> target.createConsumer(consumerQueue));
            default:
                // createQueue, createTextMessage: ucuz oldukları için doğrudan iletilir.
                try {
                    return method.invoke(target, args);
                } catch (InvocationTargetException e) {
                    throw e.getTargetException();
                }
        }
    }
}

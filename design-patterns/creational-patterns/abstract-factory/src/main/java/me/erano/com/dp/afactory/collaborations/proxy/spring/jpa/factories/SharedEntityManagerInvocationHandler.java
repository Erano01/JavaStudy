package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.EntityManagerFactory;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.TransactionTemplate;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.DeferredQuery;

// Proxy (factory) -> SharedEntityManagerCreator.SharedEntityManagerInvocationHandler
// Kendi asıl nesnesi yoktur: her çağrıyı o anki transaction'ın EntityManager'ına yönlendirir.
// Böylece tek proxy, uygulama boyunca bütün thread'ler tarafından güvenle paylaşılabilir.
public class SharedEntityManagerInvocationHandler implements InvocationHandler {

    private final EntityManagerFactory entityManagerFactory;

    public SharedEntityManagerInvocationHandler(EntityManagerFactory entityManagerFactory) {
        this.entityManagerFactory = entityManagerFactory;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        switch (method.getName()) {
            case "equals":
                return proxy == args[0];
            case "hashCode":
                return System.identityHashCode(proxy);
            case "toString":
                return "Shared EntityManager proxy";
            case "close":
                // Paylaşılan nesneyi client kapatamaz, çağrı yok sayılır.
                return null;
            case "getTransaction":
                // Transaction'ı client değil Spring yönetir.
                throw new IllegalStateException("Not allowed to create transaction on shared EntityManager");
            default:
                break;
        }

        EntityManager target = TransactionTemplate.currentEntityManager();
        if (target != null) {
            return invoke(target, method, args);
        }
        if (method.getName().equals("persist")) {
            throw new IllegalStateException("No EntityManager with actual transaction available for current thread"
                    + " - cannot reliably process 'persist' call");
        }
        // Transaction dışındaki sorgu: geçici bir EntityManager açılır, onu sorgu çalışınca DeferredQuery kapatır.
        EntityManager temporary = entityManagerFactory.createEntityManager();
        return new DeferredQuery(temporary.createQuery((String) args[0]), temporary);
    }

    private static Object invoke(EntityManager target, Method method, Object[] args) throws Throwable {
        try {
            return method.invoke(target, args);
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        }
    }
}

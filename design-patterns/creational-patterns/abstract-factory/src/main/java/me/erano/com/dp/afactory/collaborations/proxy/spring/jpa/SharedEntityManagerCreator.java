package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa;

import java.lang.reflect.Proxy;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories.EntityManager;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories.SharedEntityManagerInvocationHandler;

// org.springframework.orm.jpa.SharedEntityManagerCreator
// @PersistenceContext ile enjekte edilen EntityManager aslında burada üretilen proxy'dir.
public final class SharedEntityManagerCreator {

    private SharedEntityManagerCreator() {
    }

    public static EntityManager createSharedEntityManager(EntityManagerFactory entityManagerFactory) {
        return (EntityManager) Proxy.newProxyInstance(
                EntityManager.class.getClassLoader(),
                new Class<?>[] { EntityManager.class },
                new SharedEntityManagerInvocationHandler(entityManagerFactory));
    }
}

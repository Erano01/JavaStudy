package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.EntityTransaction;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.HibernateQuery;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.HibernateTransaction;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.Query;

// ConcreteFactory (Hibernate ailesi) -> org.hibernate.internal.SessionImpl
public class HibernateEntityManager implements EntityManager {

    private final String id;

    public HibernateEntityManager(String id) {
        this.id = id;
        System.out.println("[" + id + "] opened");
    }

    @Override
    public void persist(Object entity) {
        System.out.println("[" + id + "] persist " + entity);
    }

    @Override
    public Query createQuery(String jpql) {
        return new HibernateQuery(id, jpql);
    }

    @Override
    public EntityTransaction getTransaction() {
        return new HibernateTransaction(id);
    }

    @Override
    public void close() {
        System.out.println("[" + id + "] closed");
    }
}

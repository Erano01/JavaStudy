package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.EntityTransaction;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.EclipseLinkQuery;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.EclipseLinkTransaction;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.Query;

// ConcreteFactory (EclipseLink ailesi) -> org.eclipse.persistence.internal.jpa.EntityManagerImpl
public class EclipseLinkEntityManager implements EntityManager {

    private final String id;

    public EclipseLinkEntityManager(String id) {
        this.id = id;
        System.out.println("[" + id + "] opened");
    }

    @Override
    public void persist(Object entity) {
        System.out.println("[" + id + "] persist " + entity);
    }

    @Override
    public Query createQuery(String jpql) {
        return new EclipseLinkQuery(id, jpql);
    }

    @Override
    public EntityTransaction getTransaction() {
        return new EclipseLinkTransaction(id);
    }

    @Override
    public void close() {
        System.out.println("[" + id + "] closed");
    }
}

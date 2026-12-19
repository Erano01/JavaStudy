package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories.EntityManager;

// Proxy (product) -> SharedEntityManagerCreator.DeferredQueryInvocationHandler
// Sorgu, yaratıldığı EntityManager açıkken çalışmalıdır. Bu yüzden EntityManager sorgu bitince kapatılır.
public class DeferredQuery implements Query {

    private final Query delegate;
    private final EntityManager entityManager;

    public DeferredQuery(Query delegate, EntityManager entityManager) {
        this.delegate = delegate;
        this.entityManager = entityManager;
    }

    @Override
    public Object getSingleResult() {
        try {
            return delegate.getSingleResult();
        } finally {
            entityManager.close();
        }
    }
}

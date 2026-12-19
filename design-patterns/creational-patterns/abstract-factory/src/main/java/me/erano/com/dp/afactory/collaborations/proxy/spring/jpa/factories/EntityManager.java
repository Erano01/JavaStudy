package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.EntityTransaction;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.Query;

// AbstractFactory -> jakarta.persistence.EntityManager
// Sağlayıcının (Hibernate, EclipseLink) product'larını yaratır: Query, EntityTransaction...
// Thread-safe değildir, her transaction kendi EntityManager'ını kullanmalıdır.
public interface EntityManager extends AutoCloseable {

    void persist(Object entity);

    Query createQuery(String jpql);

    EntityTransaction getTransaction();

    @Override
    void close();
}

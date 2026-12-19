package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories.EntityManager;

// jakarta.persistence.EntityManagerFactory
public interface EntityManagerFactory {

    EntityManager createEntityManager();
}

package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories.EntityManager;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories.HibernateEntityManager;

// org.hibernate.internal.SessionFactoryImpl
public class HibernateEntityManagerFactory implements EntityManagerFactory {

    private int count;

    @Override
    public EntityManager createEntityManager() {
        return new HibernateEntityManager("Hibernate#" + (++count));
    }
}

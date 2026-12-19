package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories.EntityManager;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories.EclipseLinkEntityManager;

// org.eclipse.persistence.internal.jpa.EntityManagerFactoryImpl
public class EclipseLinkEntityManagerFactory implements EntityManagerFactory {

    private int count;

    @Override
    public EntityManager createEntityManager() {
        return new EclipseLinkEntityManager("EclipseLink#" + (++count));
    }
}

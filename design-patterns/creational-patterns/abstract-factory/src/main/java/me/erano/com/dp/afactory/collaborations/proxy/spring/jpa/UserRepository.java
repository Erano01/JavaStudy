package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories.EntityManager;

// Client -> Spring'de singleton bir @Repository, alanı @PersistenceContext ile dolar.
// Tek bir EntityManager tutuyor gibi görünür, ama elindeki proxy her transaction'da başka bir nesneye gider.
public class UserRepository {

    private final EntityManager entityManager;

    public UserRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(String name) {
        entityManager.persist("User(" + name + ")");
    }

    public long count() {
        return (Long) entityManager.createQuery("SELECT COUNT(u) FROM User u").getSingleResult();
    }
}

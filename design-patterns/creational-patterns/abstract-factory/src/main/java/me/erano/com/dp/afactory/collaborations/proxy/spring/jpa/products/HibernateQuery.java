package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products;

// ConcreteProduct (Hibernate ailesi)
public class HibernateQuery implements Query {

    private final String entityManagerId;
    private final String jpql;

    public HibernateQuery(String entityManagerId, String jpql) {
        this.entityManagerId = entityManagerId;
        this.jpql = jpql;
    }

    @Override
    public Object getSingleResult() {
        System.out.println("[" + entityManagerId + "] query: " + jpql);
        return 1L; // simülasyon
    }
}

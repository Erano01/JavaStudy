package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products;

// ConcreteProduct (Hibernate ailesi)
public class HibernateTransaction implements EntityTransaction {

    private final String entityManagerId;

    public HibernateTransaction(String entityManagerId) {
        this.entityManagerId = entityManagerId;
    }

    @Override
    public void begin() {
        System.out.println("[" + entityManagerId + "] begin");
    }

    @Override
    public void commit() {
        System.out.println("[" + entityManagerId + "] commit");
    }

    @Override
    public void rollback() {
        System.out.println("[" + entityManagerId + "] rollback");
    }
}

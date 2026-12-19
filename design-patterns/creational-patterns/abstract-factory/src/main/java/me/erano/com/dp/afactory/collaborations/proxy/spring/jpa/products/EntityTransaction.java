package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products;

// AbstractProduct -> jakarta.persistence.EntityTransaction
public interface EntityTransaction {

    void begin();

    void commit();

    void rollback();
}

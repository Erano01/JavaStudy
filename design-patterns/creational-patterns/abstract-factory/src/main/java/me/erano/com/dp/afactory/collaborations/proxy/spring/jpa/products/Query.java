package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products;

// AbstractProduct -> jakarta.persistence.Query
public interface Query {

    Object getSingleResult();
}

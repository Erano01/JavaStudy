package me.erano.com.dp.fmethod.competitions.dicontainer.spring.container;

// org.springframework.beans.factory.ObjectProvider
// Container'a bağlı bir Supplier gibidir.
public interface ObjectProvider<T> {

    T getObject();
}

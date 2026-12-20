package me.erano.com.dp.fmethod.collaborations.dicontainer.spring.container;

// org.springframework.beans.factory.BeanFactory
public interface BeanFactory {

    <T> T getBean(Class<T> beanClass);
}

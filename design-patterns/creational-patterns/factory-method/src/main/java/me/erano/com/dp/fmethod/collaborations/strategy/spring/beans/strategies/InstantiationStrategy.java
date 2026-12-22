package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.strategies;

import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container.RootBeanDefinition;
import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.creators.BeanFactory;

// Strategy -> org.springframework.beans.factory.support.InstantiationStrategy
// Supplier'dan farkı: girdi alır. Tek bir strategy nesnesi bütün bean'leri yaratabilir.
// Sadeleştirme: gerçekte constructor argümanı ve @Bean metodu için iki overload daha vardır.
public interface InstantiationStrategy {

    Object instantiate(RootBeanDefinition definition, String beanName, BeanFactory owner);
}

package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.strategies;

import java.lang.reflect.Constructor;

import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container.RootBeanDefinition;
import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.creators.BeanFactory;

// ConcreteStrategy -> org.springframework.beans.factory.support.SimpleInstantiationStrategy
// Sınıfın kendisini reflection ile yaratır, me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysisookup desteklemez.
public class SimpleInstantiationStrategy implements InstantiationStrategy {

    @Override
    public Object instantiate(RootBeanDefinition definition, String beanName, BeanFactory owner) {
        if (definition.hasMethodOverrides()) {
            return instantiateWithMethodInjection(definition, beanName, owner);
        }
        try {
            Constructor<?> constructor = definition.getBeanClass().getDeclaredConstructor();
            constructor.setAccessible(true);
            return constructor.newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to instantiate bean '" + beanName + "'", e);
        }
    }

    // Alt strategy'nin dolduracağı adım
    protected Object instantiateWithMethodInjection(RootBeanDefinition definition, String beanName, BeanFactory owner) {
        throw new UnsupportedOperationException("Method Injection not supported in SimpleInstantiationStrategy");
    }
}

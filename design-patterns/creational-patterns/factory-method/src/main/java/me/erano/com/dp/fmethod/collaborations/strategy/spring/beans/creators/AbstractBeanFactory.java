package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.creators;

import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container.RootBeanDefinition;

// Creator -> org.springframework.beans.factory.support.AbstractBeanFactory
// Scope ve singleton cache'i burada, bean'in nasıl yaratılacağı alt sınıfta.
public abstract class AbstractBeanFactory implements BeanFactory {

    private final Map<String, Object> singletonObjects = new HashMap<>();

    // Factory method'u kullanan iş mantığı (gerçekte doGetBean())
    @Override
    public Object getBean(String name) {
        RootBeanDefinition definition = getBeanDefinition(name);
        if (!definition.isSingleton()) {
            return createBean(name, definition);
        }
        Object bean = singletonObjects.get(name);
        if (bean == null) {
            bean = createBean(name, definition);
            singletonObjects.put(name, bean);
        }
        return bean;
    }

    protected abstract RootBeanDefinition getBeanDefinition(String name);

    // factory method -> gerçekte üçüncü parametre olarak constructor argümanlarını da alır
    protected abstract Object createBean(String name, RootBeanDefinition definition);
}

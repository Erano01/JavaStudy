package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.creators;

import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container.RootBeanDefinition;

// org.springframework.beans.factory.support.DefaultListableBeanFactory -> bean tanımlarını saklar
// ApplicationContext'lerin içinde çalışan asıl container budur.
public class DefaultListableBeanFactory extends AbstractAutowireCapableBeanFactory {

    private final Map<String, RootBeanDefinition> beanDefinitions = new HashMap<>();

    public void registerBeanDefinition(String name, RootBeanDefinition definition) {
        beanDefinitions.put(name, definition);
    }

    @Override
    protected RootBeanDefinition getBeanDefinition(String name) {
        RootBeanDefinition definition = beanDefinitions.get(name);
        if (definition == null) {
            throw new IllegalStateException("No bean named '" + name + "'");
        }
        return definition;
    }
}

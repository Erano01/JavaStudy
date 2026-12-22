package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container;

import java.lang.reflect.Method;

// org.springframework.beans.factory.support.RootBeanDefinition -> bean'in tarifi, strategy'nin girdisi
public class RootBeanDefinition {

    private final Class<?> beanClass;
    private final Scope scope;

    public RootBeanDefinition(Class<?> beanClass, Scope scope) {
        this.beanClass = beanClass;
        this.scope = scope;
    }

    public Class<?> getBeanClass() {
        return beanClass;
    }

    public boolean isSingleton() {
        return scope == Scope.SINGLETON;
    }

    // Container'ın override etmesi gereken metot var mı?
    // Sadeleştirme: gerçekte me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysisookup'ları AutowiredAnnotationBeanPostProcessor bulup buraya LookupOverride olarak ekler.
    public boolean hasMethodOverrides() {
        for (Method method : beanClass.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Lookup.class)) {
                return true;
            }
        }
        return false;
    }
}

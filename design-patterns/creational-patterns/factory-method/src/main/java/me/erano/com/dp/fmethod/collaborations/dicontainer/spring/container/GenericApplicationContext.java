package me.erano.com.dp.fmethod.collaborations.dicontainer.spring.container;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

// DI container -> org.springframework.context.support.GenericApplicationContext'in sadeleştirilmiş hali
public class GenericApplicationContext implements BeanFactory {

    private final Map<Class<?>, Scope> scopes = new HashMap<>();
    private final Map<Class<?>, Supplier<?>> beanSuppliers = new HashMap<>();
    private final Map<Class<?>, Object> singletons = new HashMap<>();

    public <T> void registerBean(Class<T> beanClass, Scope scope, Supplier<? extends T> supplier) {
        scopes.put(beanClass, scope);
        beanSuppliers.put(beanClass, supplier);
    }

    @Override
    public <T> T getBean(Class<T> beanClass) {
        Supplier<?> supplier = beanSuppliers.get(beanClass);
        if (supplier == null) {
            throw new IllegalStateException("No bean of type " + beanClass.getSimpleName());
        }
        if (scopes.get(beanClass) == Scope.PROTOTYPE) {
            return beanClass.cast(supplier.get());
        }
        Object bean = singletons.get(beanClass);
        if (bean == null) {
            bean = supplier.get();
            singletons.put(beanClass, bean);
        }
        return beanClass.cast(bean);
    }
}

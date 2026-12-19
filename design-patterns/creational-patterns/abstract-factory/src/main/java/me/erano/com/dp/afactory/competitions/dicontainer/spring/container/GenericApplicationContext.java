package me.erano.com.dp.afactory.competitions.dicontainer.spring.container;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

// DI container -> org.springframework.context.support.GenericApplicationContext'in sadeleştirilmiş hali
// İçinde Supplier registry var, ama Abstract Factory'den farklı olarak product'ı client istemez:
// container nesneleri açılışta bir kez (singleton) yaratır ve client'a constructor'dan verir.
public class GenericApplicationContext {

    private final Map<Class<?>, Supplier<?>> beanSuppliers = new LinkedHashMap<>();
    private final Map<Class<?>, Object> singletons = new HashMap<>();

    public <T> void registerBean(Class<T> beanClass, Supplier<? extends T> supplier) {
        beanSuppliers.put(beanClass, supplier);
    }

    // Uygulama açılışı: kayıtlı bütün bean'ler yaratılır.
    public void refresh() {
        beanSuppliers.keySet().forEach(this::getBean);
    }

    // Bean henüz yoksa yaratılır, böylece kayıt sırası önemli olmaz.
    public <T> T getBean(Class<T> beanClass) {
        Object bean = singletons.get(beanClass);
        if (bean == null) {
            Supplier<?> supplier = beanSuppliers.get(beanClass);
            if (supplier == null) {
                throw new IllegalStateException("No bean of type " + beanClass.getSimpleName());
            }
            bean = supplier.get();
            singletons.put(beanClass, bean);
        }
        return beanClass.cast(bean);
    }
}

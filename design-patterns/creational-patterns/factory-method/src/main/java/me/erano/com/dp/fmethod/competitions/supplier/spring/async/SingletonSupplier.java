package me.erano.com.dp.fmethod.competitions.supplier.spring.async;

import java.util.function.Supplier;

// org.springframework.util.function.SingletonSupplier -> sonucu saklayan Supplier
// collaborations.supplier.commonslang'daki LazyInitializer ile aynı işi yapar, farkı:
// LazyInitializer'da override edilebilen initialize() vardır, burada yoktur. Tek yol supplier vermektir.
public class SingletonSupplier<T> implements Supplier<T> {

    private final Supplier<? extends T> instanceSupplier;
    private final Supplier<? extends T> defaultSupplier;
    private volatile T singletonInstance;

    // instanceSupplier null ise veya null dönerse defaultSupplier kullanılır
    public SingletonSupplier(Supplier<? extends T> instanceSupplier, Supplier<? extends T> defaultSupplier) {
        this.instanceSupplier = instanceSupplier;
        this.defaultSupplier = defaultSupplier;
    }

    // Double-checked locking. Gerçekte synchronized yerine ReentrantLock kullanır.
    @Override
    public T get() {
        T instance = singletonInstance;
        if (instance == null) {
            synchronized (this) {
                instance = singletonInstance;
                if (instance == null) {
                    if (instanceSupplier != null) {
                        instance = instanceSupplier.get();
                    }
                    if (instance == null && defaultSupplier != null) {
                        instance = defaultSupplier.get();
                    }
                    singletonInstance = instance;
                }
            }
        }
        return instance;
    }
}

package me.erano.com.dp.fmethod.collaborations.supplier.commonslang.concurrent.creators;

import java.util.function.Supplier;

// Creator (factory method'u kullanan iş mantığı) -> org.apache.commons.lang3.concurrent.LazyInitializer
// GoF Implementation 3'teki lazy initialization'ın thread-safe hali (classic.gof.lazyinitialization ile karşılaştır).
// Nesne ilk get()'te bir kez yaratılır, aynı anda gelen thread'ler bekler, sonraki çağrılar kilitsizdir.
//
// 3.13: public abstract class LazyInitializer<T> -> initialize() abstract, alt sınıf yazmak zorunlu
// 3.14: public class LazyInitializer<T>          -> builder ile supplier verilir, alt sınıf isteğe bağlı
public class LazyInitializer<T> extends AbstractConcurrentInitializer<T> {

    // null da geçerli bir sonuç olabilir, "henüz yaratılmadı" için ayrı bir işaret nesnesi kullanılır
    private static final Object NO_INIT = new Object();

    @SuppressWarnings("unchecked")
    private volatile T object = (T) NO_INIT;

    public LazyInitializer() {
    }

    private LazyInitializer(Supplier<? extends T> initializer) {
        super(initializer);
    }

    public static <T> Builder<T> builder() {
        return new Builder<>();
    }

    // Double-checked locking (Effective Java): volatile alan bir kez okunur, kilit sadece ilk seferde alınır
    @Override
    public T get() {
        T result = object;
        if (result == NO_INIT) {
            synchronized (this) {
                result = object;
                if (result == NO_INIT) {
                    object = result = initialize();
                }
            }
        }
        return result;
    }

    @Override
    public boolean isInitialized() {
        return object != NO_INIT;
    }

    // org.apache.commons.lang3.concurrent.LazyInitializer.Builder
    // Sadeleştirme: gerçekte AbstractBuilder'dan gelen karmaşık generic parametreleri ve setCloser() vardır.
    // get() adı gerçekte de böyledir: Builder kendisi de bir supplier'dır (AbstractSupplier).
    public static class Builder<T> {

        private Supplier<? extends T> initializer = () -> null;

        public Builder<T> setInitializer(Supplier<? extends T> initializer) {
            this.initializer = initializer != null ? initializer : () -> null;
            return this;
        }

        public LazyInitializer<T> get() {
            return new LazyInitializer<>(initializer);
        }
    }
}

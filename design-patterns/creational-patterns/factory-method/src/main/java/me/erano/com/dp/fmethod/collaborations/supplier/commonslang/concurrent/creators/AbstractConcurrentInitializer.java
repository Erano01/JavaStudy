package me.erano.com.dp.fmethod.collaborations.supplier.commonslang.concurrent.creators;

import java.util.Objects;
import java.util.function.Supplier;

// Creator (factory method'un varsayılanı) -> org.apache.commons.lang3.concurrent.AbstractConcurrentInitializer (3.14+)
// ThreadLocal.withInitial'dan farkı: supplier'ı gizli bir alt sınıf değil, Creator'ın kendisi tutar.
// factory method'un varsayılanı supplier'ı çağırır, yani alt sınıf gerekmez ama override hâlâ mümkündür.
// Sadeleştirme: gerçekte FailableSupplier tutar ve fırlatılan exception'ı ConcurrentException'a sarar.
// Nesneyi kapatmak için ayrı bir closer (FailableConsumer) da alır.
public abstract class AbstractConcurrentInitializer<T> implements ConcurrentInitializer<T> {

    private final Supplier<? extends T> initializer;

    // Alt sınıf yazanlar için: supplier verilmezse varsayılan null döner (gerçekte FailableSupplier.nul())
    public AbstractConcurrentInitializer() {
        this(() -> null);
    }

    // Builder için. Gerçekte de public değildir.
    AbstractConcurrentInitializer(Supplier<? extends T> initializer) {
        this.initializer = Objects.requireNonNull(initializer, "initializer");
    }

    // factory method -> 3.13'te LazyInitializer'da abstract'tı, 3.14'te varsayılanı supplier'a devreder
    protected T initialize() {
        return initializer.get();
    }

    public abstract boolean isInitialized();
}

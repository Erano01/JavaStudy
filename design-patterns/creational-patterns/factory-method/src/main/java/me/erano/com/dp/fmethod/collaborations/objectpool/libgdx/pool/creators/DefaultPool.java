package me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.creators;

// ConcreteCreator -> com.badlogic.gdx.utils.DefaultPool
// Factory method'u override eder ama yaratmayı dışarıdan verilen supplier'a devreder (Supplier işbirliği).
// Böylece her nesne türü için yeni bir Pool alt sınıfı yazmak gerekmez: new DefaultPool<>(Bullet::new)
public class DefaultPool<T> extends Pool<T> {

    private final PoolSupplier<T> poolTypeSupplier;

    public DefaultPool(PoolSupplier<T> supplier) {
        this(supplier, Integer.MAX_VALUE);
    }

    public DefaultPool(PoolSupplier<T> supplier, int max) {
        super(max);
        this.poolTypeSupplier = supplier;
    }

    @Override
    protected T newObject() {
        return poolTypeSupplier.get();
    }

    // com.badlogic.gdx.utils.DefaultPool.PoolSupplier -> java.util.function.Supplier yerine kendi arayüzünü tanımlar
    // Bullet::new veya () -> new Bullet() verilebilir.
    public interface PoolSupplier<T> {
        T get();
    }
}

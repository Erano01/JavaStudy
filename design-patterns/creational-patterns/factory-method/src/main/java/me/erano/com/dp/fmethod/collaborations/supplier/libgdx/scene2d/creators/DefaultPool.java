package me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.creators;

// ConcreteCreator -> com.badlogic.gdx.utils.DefaultPool (libGDX PR #7474, 2025)
// Factory method'u override eder, yaratmayı supplier'a devreder. Her action türü için Pool alt sınıfı yazılmaz.
//
// Neden eklendi (PR açıklamasından): önceki varsayılan ReflectionPool parametresiz constructor'ı reflection ile
// çağırıyordu. ProGuard/R8 ve reflection'ı kısıtlayan platformlarda bu bozulabiliyordu, constructor yoksa hata
// ancak çalışırken çıkıyordu. MyClass::new ise derlenirken kontrol edilir ve constructor dışı yaratma yollarını da
// kabul eder.
public class DefaultPool<T> extends Pool<T> {

    private final PoolSupplier<T> poolTypeSupplier;

    public DefaultPool(PoolSupplier<T> supplier) {
        this.poolTypeSupplier = supplier;
    }

    @Override
    protected T newObject() {
        return poolTypeSupplier.get();
    }

    // com.badlogic.gdx.utils.DefaultPool.PoolSupplier
    public interface PoolSupplier<T> {
        T get();
    }
}

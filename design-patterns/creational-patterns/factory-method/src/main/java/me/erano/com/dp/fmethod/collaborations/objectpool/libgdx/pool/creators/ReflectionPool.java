package me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.creators;

import java.lang.reflect.Constructor;

// ConcreteCreator -> com.badlogic.gdx.utils.ReflectionPool
// Nesneyi parametresiz constructor'ı reflection ile çağırarak yaratır.
// Güncel libGDX'te deprecated'dır, yerine DefaultPool önerilir (PR #7474): ProGuard/R8 ve reflection'ı kısıtlayan
// platformlarda bozulabilir, constructor yoksa hata ancak çalışırken çıkar. Ayrıntısı: supplier.libgdx.scene2d.creators.DefaultPool
// Sadeleştirme: gerçekte libGDX'in ClassReflection sarmalayıcısını kullanır.
@Deprecated
public class ReflectionPool<T> extends Pool<T> {

    private final Constructor<T> constructor;

    public ReflectionPool(Class<T> type) {
        this(type, Integer.MAX_VALUE);
    }

    public ReflectionPool(Class<T> type, int max) {
        super(max);
        try {
            constructor = type.getDeclaredConstructor();
            constructor.setAccessible(true);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Class cannot be created (missing no-arg constructor): " + type.getName(), e);
        }
    }

    @Override
    protected T newObject() {
        try {
            return constructor.newInstance();
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unable to create new instance: " + constructor.getDeclaringClass().getName(), e);
        }
    }
}

package me.erano.com.dp.fmethod.collaborations.supplier.jdk.threadlocal.creators;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Supplier;

// Creator -> java.lang.ThreadLocal
// Her thread'e kendi nesnesini verir. Nesne, bir thread get()'i ilk çağırdığında factory method ile yaratılır.
// Sadeleştirme: gerçekte değerler ters tarafta durur: her Thread kendi ThreadLocalMap'ini tutar, anahtar ThreadLocal'dır.
public class ThreadLocal<T> {

    private final Map<Thread, T> values = Collections.synchronizedMap(new WeakHashMap<>());

    // factory method -> varsayılanı null döner
    // Java 8'den önce tek yol anonim bir alt sınıfla bunu override etmekti.
    protected T initialValue() {
        return null;
    }

    // Alt sınıf yazmadan ConcreteCreator elde etmenin yolu: supplier'ı tutan gizli alt sınıfı döner
    public static <S> ThreadLocal<S> withInitial(Supplier<? extends S> supplier) {
        return new SuppliedThreadLocal<>(supplier);
    }

    // Factory method'u kullanan iş mantığı: bu thread için değer yoksa yarattırır
    public T get() {
        Thread thread = Thread.currentThread();
        if (values.containsKey(thread)) { // null da geçerli bir değerdir, get() != null yetmez
            return values.get(thread);
        }
        return setInitialValue(thread);
    }

    private T setInitialValue(Thread thread) {
        T value = initialValue();
        values.put(thread, value);
        return value;
    }

    public void set(T value) {
        values.put(Thread.currentThread(), value);
    }

    // Bir sonraki get() initialValue()'yu tekrar çağırır
    public void remove() {
        values.remove(Thread.currentThread());
    }

    // ConcreteCreator -> java.lang.ThreadLocal.SuppliedThreadLocal
    // Kullanıcı görmez: factory method'u override eder, yaratmayı supplier'a devreder.
    // Böylece her ilk değer için yeni bir alt sınıf yazmak gerekmez.
    private static final class SuppliedThreadLocal<T> extends ThreadLocal<T> {

        private final Supplier<? extends T> supplier;

        SuppliedThreadLocal(Supplier<? extends T> supplier) {
            if (supplier == null) {
                throw new NullPointerException();
            }
            this.supplier = supplier;
        }

        @Override
        protected T initialValue() {
            return supplier.get();
        }
    }
}

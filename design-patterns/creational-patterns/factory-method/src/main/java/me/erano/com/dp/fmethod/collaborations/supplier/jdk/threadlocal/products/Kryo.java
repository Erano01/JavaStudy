package me.erano.com.dp.fmethod.collaborations.supplier.jdk.threadlocal.products;

import java.util.ArrayList;
import java.util.List;

// Product -> com.esotericsoftware.kryo.Kryo (oyun sunucularında KryoNet ile paket serileştirmek için kullanılır)
// Thread-safe değildir ve kurulumu pahalıdır: her sınıf tek tek kaydedilir. Bu yüzden her thread'e ayrı bir tane verilir.
// Sadeleştirme: gerçekte register() bir Registration döner ve serileştirme Input/Output ile yapılır. id sadece
// hangi thread'in hangi nesneyi aldığını görmek içindir.
public class Kryo {

    private static int created;

    public final int id;
    private final List<Class<?>> registered = new ArrayList<>();

    public Kryo() {
        synchronized (Kryo.class) {
            id = ++created;
        }
    }

    public void register(Class<?> type) {
        registered.add(type);
    }

    public boolean isRegistered(Class<?> type) {
        return registered.contains(type);
    }

    @Override
    public String toString() {
        return "Kryo#" + id;
    }
}

package me.erano.com.dp.fmethod.collaborations.supplier.jdk.threadlocal;

import me.erano.com.dp.fmethod.collaborations.supplier.jdk.threadlocal.creators.ThreadLocal;
import me.erano.com.dp.fmethod.collaborations.supplier.jdk.threadlocal.products.Kryo;

// Client -> Kryo README'sinin Pooling bölümündeki kullanım
// İki ThreadLocal da aynı işi yapar, farkı ConcreteCreator'ın nereden geldiğidir.
public class PacketSerializer {

    // Kryo README'deki hali: ConcreteCreator anonim alt sınıftır, initialValue()'yu kullanıcı override eder
    public static final ThreadLocal<Kryo> kryos = new ThreadLocal<>() {
        @Override
        protected Kryo initialValue() {
            return createKryo();
        }
    };

    // withInitial: alt sınıf yazılmaz, ConcreteCreator'ı (SuppliedThreadLocal) JDK verir
    public static final ThreadLocal<Kryo> suppliedKryos = ThreadLocal.withInitial(PacketSerializer::createKryo);

    private static Kryo createKryo() {
        Kryo kryo = new Kryo();
        kryo.register(String.class);
        kryo.register(float[].class);
        return kryo;
    }
}

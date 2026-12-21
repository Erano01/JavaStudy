package me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.products;

// Product (wrap) -> org.apache.commons.pool2.PooledObject
// Havuzun asıl nesneye dokunmadan tuttuğu bilgileri taşıyan sarmalayıcı: durumu, kaç kez ödünç verildiği.
// Sadeleştirme: gerçekte yaratılma ve son kullanım zamanlarını, PooledObjectState ile ayrıntılı durumu da tutar.
public interface PooledObject<T> {

    T getObject();

    // Havuzdan çıkarken: boştaysa ödünç verildi olarak işaretler
    boolean allocate();

    // Havuza dönerken: ödünçteyse boşta olarak işaretler
    boolean deallocate();

    long getBorrowedCount();
}

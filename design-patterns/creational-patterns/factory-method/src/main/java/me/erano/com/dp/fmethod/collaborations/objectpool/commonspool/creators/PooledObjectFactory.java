package me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.creators;

import me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.products.PooledObject;

// org.apache.commons.pool2.PooledObjectFactory
// Havuzun nesne yaşam döngüsünü devrettiği arayüz. Havuz sadece bunu tanır.
public interface PooledObjectFactory<T> {

    PooledObject<T> makeObject() throws Exception;

    // Havuzdan çıkarken
    void activateObject(PooledObject<T> pooledObject) throws Exception;

    // Havuza dönerken: nesneyi bir sonraki kullanıcı için temizler
    void passivateObject(PooledObject<T> pooledObject) throws Exception;

    // Sadeleştirme: havuz bunu çağırmaz, gerçekte testOnBorrow/testOnReturn açıkken çağrılır
    boolean validateObject(PooledObject<T> pooledObject);

    void destroyObject(PooledObject<T> pooledObject) throws Exception;
}

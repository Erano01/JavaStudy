package me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.creators;

import java.util.Objects;

import me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.products.PooledObject;

// Creator -> org.apache.commons.pool2.BasePooledObjectFactory
// Factory method havuzun değil bu nesnenin içindedir: havuz -> factory nesnesi (composition) -> factory method (kalıtım).
// makeObject() iki factory method'u sabit sırayla çağırır (Template Method): önce yarat, sonra sarmala.
// Diğer yaşam döngüsü metotları boştur, alt sınıf sadece ihtiyaç duyduğunu override eder.
public abstract class BasePooledObjectFactory<T> implements PooledObjectFactory<T> {

    // factory method -> asıl nesne
    public abstract T create() throws Exception;

    // factory method -> havuzun tuttuğu sarmalayıcı
    public abstract PooledObject<T> wrap(T object);

    // Factory method'ları kullanan iş mantığı
    @Override
    public PooledObject<T> makeObject() throws Exception {
        return wrap(Objects.requireNonNull(create(), () -> String.format("%s.create() returned null", getClass().getName())));
    }

    @Override
    public void activateObject(PooledObject<T> pooledObject) throws Exception {
        // varsayılan: bir şey yapma
    }

    @Override
    public void passivateObject(PooledObject<T> pooledObject) throws Exception {
        // varsayılan: bir şey yapma
    }

    @Override
    public boolean validateObject(PooledObject<T> pooledObject) {
        return true;
    }

    @Override
    public void destroyObject(PooledObject<T> pooledObject) throws Exception {
        // varsayılan: bir şey yapma
    }
}

package me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.creators;

import me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.products.DefaultPooledObject;
import me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.products.PooledObject;

// ConcreteCreator -> Commons Pool dokümanındaki örnek (https://commons.apache.org/proper/commons-pool/examples.html)
// Kullanıcı havuz yazmaz, sadece nesnenin nasıl yaratılıp temizleneceğini söyler.
public class StringBufferFactory extends BasePooledObjectFactory<StringBuffer> {

    @Override
    public StringBuffer create() {
        return new StringBuffer();
    }

    // Kendi PooledObject'ini yazmak için bir sebep yoksa varsayılan sarmalayıcı kullanılır
    @Override
    public PooledObject<StringBuffer> wrap(StringBuffer buffer) {
        return new DefaultPooledObject<>(buffer);
    }

    // Havuza dönen buffer'ı boşaltır
    @Override
    public void passivateObject(PooledObject<StringBuffer> pooledObject) {
        pooledObject.getObject().setLength(0);
    }
}

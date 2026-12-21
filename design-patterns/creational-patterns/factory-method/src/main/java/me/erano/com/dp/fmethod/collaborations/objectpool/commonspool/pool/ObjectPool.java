package me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.pool;

// org.apache.commons.pool2.ObjectPool
// Sadeleştirme: invalidateObject(), clear() ve close() yoktur.
public interface ObjectPool<T> {

    T borrowObject() throws Exception;

    void returnObject(T object) throws Exception;

    // Havuzu önceden doldurmak için
    void addObject() throws Exception;

    int getNumIdle();

    int getNumActive();
}

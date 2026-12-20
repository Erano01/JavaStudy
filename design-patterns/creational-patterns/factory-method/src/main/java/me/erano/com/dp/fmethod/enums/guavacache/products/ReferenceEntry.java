package me.erano.com.dp.fmethod.enums.guavacache.products;

// Product -> com.google.common.cache.ReferenceEntry
// Cache'teki tek bir kayıt. Aynı bucket'a düşen kayıtlar next ile zincir oluşturur.
// Sadeleştirme: value tutulmaz.
public interface ReferenceEntry<K> {

    // Weak key toplandıysa null döner
    K getKey();

    int getHash();

    ReferenceEntry<K> getNext();

    // Sadece erişim zamanı tutan kayıtlar destekler
    default long getAccessTime() {
        throw new UnsupportedOperationException();
    }

    default void setAccessTime(long time) {
        throw new UnsupportedOperationException();
    }
}

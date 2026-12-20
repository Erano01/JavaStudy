package me.erano.com.dp.fmethod.enums.guavacache.creators;

import me.erano.com.dp.fmethod.enums.guavacache.products.ReferenceEntry;
import me.erano.com.dp.fmethod.enums.guavacache.products.StrongAccessEntry;
import me.erano.com.dp.fmethod.enums.guavacache.products.StrongEntry;
import me.erano.com.dp.fmethod.enums.guavacache.products.WeakAccessEntry;
import me.erano.com.dp.fmethod.enums.guavacache.products.WeakEntry;

// com.google.common.cache.LocalCache.EntryFactory
// Creator: enum'un kendisi. ConcreteCreator: her enum sabiti.
//
// Adı Factory ama Abstract Factory değil: tek product üretir (ReferenceEntry) ve onu copyEntry()'de kendisi de kullanır.
//
// Enum neden uygun: seçenekler sabit (strong/weak key x erişim takibi) ve creator state tutmuyor.
// Sınırı: dışarıdan yeni creator eklenemez.
//
// Sadeleştirme: gerçekte yazma zamanı için de sabitler vardır, toplam 8 tanedir.
public enum EntryFactory {

    STRONG {
        @Override
        public <K> ReferenceEntry<K> newEntry(K key, int hash, ReferenceEntry<K> next) {
            return new StrongEntry<>(key, hash, next);
        }
    },

    STRONG_ACCESS {
        @Override
        public <K> ReferenceEntry<K> newEntry(K key, int hash, ReferenceEntry<K> next) {
            return new StrongAccessEntry<>(key, hash, next);
        }

        @Override
        public <K> ReferenceEntry<K> copyEntry(ReferenceEntry<K> original, ReferenceEntry<K> newNext, K key) {
            ReferenceEntry<K> newEntry = super.copyEntry(original, newNext, key);
            copyAccessEntry(original, newEntry);
            return newEntry;
        }
    },

    WEAK {
        @Override
        public <K> ReferenceEntry<K> newEntry(K key, int hash, ReferenceEntry<K> next) {
            return new WeakEntry<>(key, hash, next);
        }
    },

    WEAK_ACCESS {
        @Override
        public <K> ReferenceEntry<K> newEntry(K key, int hash, ReferenceEntry<K> next) {
            return new WeakAccessEntry<>(key, hash, next);
        }

        @Override
        public <K> ReferenceEntry<K> copyEntry(ReferenceEntry<K> original, ReferenceEntry<K> newNext, K key) {
            ReferenceEntry<K> newEntry = super.copyEntry(original, newNext, key);
            copyAccessEntry(original, newEntry);
            return newEntry;
        }
    };

    // factory method
    public abstract <K> ReferenceEntry<K> newEntry(K key, int hash, ReferenceEntry<K> next);

    // Factory method'u kullanan iş mantığı: hangi entry tipinin geldiğini bilmez
    public <K> ReferenceEntry<K> copyEntry(ReferenceEntry<K> original, ReferenceEntry<K> newNext, K key) {
        return newEntry(key, original.getHash(), newNext);
    }

    <K> void copyAccessEntry(ReferenceEntry<K> original, ReferenceEntry<K> newEntry) {
        newEntry.setAccessTime(original.getAccessTime());
    }

    // Cache ayarlarına uyan creator'ı seçer
    public static EntryFactory getFactory(boolean weakKeys, boolean usesAccess) {
        if (weakKeys) {
            return usesAccess ? WEAK_ACCESS : WEAK;
        }
        return usesAccess ? STRONG_ACCESS : STRONG;
    }
}

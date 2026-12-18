package me.erano.com.dp.afactory.enums.guavacache.factories;

import me.erano.com.dp.afactory.enums.guavacache.products.EqualsEquivalence;
import me.erano.com.dp.afactory.enums.guavacache.products.Equivalence;
import me.erano.com.dp.afactory.enums.guavacache.products.IdentityEquivalence;
import me.erano.com.dp.afactory.enums.guavacache.products.SoftValueReference;
import me.erano.com.dp.afactory.enums.guavacache.products.StrongValueReference;
import me.erano.com.dp.afactory.enums.guavacache.products.ValueReference;
import me.erano.com.dp.afactory.enums.guavacache.products.WeakValueReference;

// com.google.common.cache.LocalCache.Strength
// AbstractFactory: enum'un kendisi (abstract metotlar). ConcreteFactory: her enum sabiti.
//
// Aile uyumu: toplanabilen (soft/weak) referanslar == ile, strong referanslar equals() ile karşılaştırılır.
// İkisi aynı sabitte durduğu için yanlış eşleştirilemez.
//
// Enum neden uygun: aile kümesi sabit ve factory state tutmuyor. Her sabit ayrıca hazır bir singleton'dır.
// Sınırı: dışarıdan yeni aile eklenemez. Gerekseydi enum bir interface uygulardı (Effective Java, Item 38).
public enum Strength {

    STRONG {
        @Override
        public <V> ValueReference<V> referenceValue(V value) {
            return new StrongValueReference<>(value);
        }

        @Override
        public Equivalence defaultEquivalence() {
            return EqualsEquivalence.INSTANCE;
        }
    },

    SOFT {
        @Override
        public <V> ValueReference<V> referenceValue(V value) {
            return new SoftValueReference<>(value);
        }

        @Override
        public Equivalence defaultEquivalence() {
            return IdentityEquivalence.INSTANCE;
        }
    },

    WEAK {
        @Override
        public <V> ValueReference<V> referenceValue(V value) {
            return new WeakValueReference<>(value);
        }

        @Override
        public Equivalence defaultEquivalence() {
            return IdentityEquivalence.INSTANCE;
        }
    };

    public abstract <V> ValueReference<V> referenceValue(V value);

    public abstract Equivalence defaultEquivalence();
}

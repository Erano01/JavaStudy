package me.erano.com.dp.afactory.enums.guavacache.products;

// AbstractProduct -> com.google.common.cache.LocalCache.ValueReference
// Cache değeri doğrudan değil, bunun üzerinden tutar.
public interface ValueReference<V> {

    // Değer garbage collector tarafından toplandıysa null döner.
    V get();
}

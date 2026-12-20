package me.erano.com.dp.fmethod.classic.javase.collections;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;

// Creator (interface) -> java.lang.Iterable
// Interface state tutamaz, bu yüzden iş mantığı default method'lardadır. Factory method'lar da public olmak zorundadır.
public interface Iterable<T> {

    // Factory method, varsayılanı yok: alt sınıf override etmek zorunda
    Iterator<T> iterator();

    // Factory method, varsayılanı var: override isteğe bağlı
    // Varsayılan her koleksiyonda çalışır ama eleman sayısını bilmez.
    default Spliterator<T> spliterator() {
        return Spliterators.spliteratorUnknownSize(iterator(), 0);
    }

    // Factory method'u kullanan iş mantığı: hangi iterator'ın geldiğini bilmez
    default void forEach(Consumer<? super T> action) {
        Iterator<T> iterator = iterator();
        while (iterator.hasNext()) {
            action.accept(iterator.next());
        }
    }
}

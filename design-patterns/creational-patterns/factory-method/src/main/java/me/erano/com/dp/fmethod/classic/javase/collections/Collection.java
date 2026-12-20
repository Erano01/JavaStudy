package me.erano.com.dp.fmethod.classic.javase.collections;

import java.util.stream.Stream;
import java.util.stream.StreamSupport;

// Creator (interface) -> java.util.Collection
public interface Collection<E> extends Iterable<E> {

    boolean add(E element);

    // Diğer factory method'u (spliterator) kullanan iş mantığı
    default Stream<E> stream() {
        return StreamSupport.stream(spliterator(), false);
    }
}

package me.erano.com.gof.list;

import java.util.ArrayList;
import java.util.Random;

// ConcreteAggregate -> elemanları sıralı tutan olasılıksal liste.
// Kitap yalnızca adını ve iterator'ını anlatıyor, içi basit bir skip list gerçekleştirimidir.
public class SkipList<T extends Comparable<T>> implements AbstractList<T> {

    private static final int MAX_LEVEL = 8;

    static class Node<T> {
        final T item;
        final java.util.List<Node<T>> next = new ArrayList<>(); // next.get(i): i. seviyedeki sonraki düğüm

        Node(T item, int levels) {
            this.item = item;
            for (int i = 0; i < levels; i++) {
                next.add(null);
            }
        }
    }

    private final Node<T> head = new Node<>(null, MAX_LEVEL);
    private final Random random = new Random();
    private int count;

    @Override
    public int count() {
        return count;
    }

    @Override
    public void add(T item) {
        Node<T> added = new Node<>(item, randomLevels());
        Node<T> node = head;
        for (int level = MAX_LEVEL - 1; level >= 0; level--) {
            while (node.next.get(level) != null && node.next.get(level).item.compareTo(item) <= 0) {
                node = node.next.get(level);
            }
            if (level < added.next.size()) {
                added.next.set(level, node.next.get(level));
                node.next.set(level, added);
            }
        }
        count++;
    }

    @Override
    public Iterator<T> createIterator() {
        return new SkipListIterator<>(this);
    }

    // Tüm elemanlar en alt seviyede (0) bağlıdır
    Node<T> firstNode() {
        return head.next.get(0);
    }

    private int randomLevels() {
        int levels = 1;
        while (levels < MAX_LEVEL && random.nextBoolean()) {
            levels++;
        }
        return levels;
    }
}

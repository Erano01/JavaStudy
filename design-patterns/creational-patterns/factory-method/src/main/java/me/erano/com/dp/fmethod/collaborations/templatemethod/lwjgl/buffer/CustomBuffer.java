package me.erano.com.dp.fmethod.collaborations.templatemethod.lwjgl.buffer;

import java.nio.ByteBuffer;

// Creator ve Product -> org.lwjgl.system.CustomBuffer
// LWJGL'de native belleğe (C kütüphanelerinin kullandığı belleğe) bakan buffer'ların ortak üst sınıfı.
// Burada Creator ile Product aynı hiyerarşidir: her buffer kendi tipinde yeni bir buffer yaratır.
//
// Sadeleştirme: gerçek bellek adresi yerine container içindeki byte konumu kullanılır.
public abstract class CustomBuffer<SELF extends CustomBuffer<SELF>> {

    protected final ByteBuffer container;
    protected final int address;
    protected int position;
    protected final int capacity;

    protected CustomBuffer(int address, ByteBuffer container, int position, int capacity) {
        this.address = address;
        this.container = container;
        this.position = position;
        this.capacity = capacity;
    }

    // Template Method: sınırları kontrol et -> yeni adresi hesapla -> yarat
    // Elemanın boyutunu ve yaratılacak tipi alt sınıf belirler, sıra değişmez.
    // Veri kopyalanmaz, yeni buffer aynı belleğe bakar.
    // Gerçekte final değildir.
    public final SELF slice(int offset, int length) {
        int start = position + offset;
        if (offset < 0 || start > capacity) {
            throw new IllegalArgumentException("offset: " + offset);
        }
        if (length < 0 || capacity - start < length) {
            throw new IllegalArgumentException("length: " + length);
        }
        return create(address + start * sizeof(), container, 0, length);
    }

    // Aynı factory method'u kullanan ikinci metot: konumu bağımsız, belleği ortak bir buffer döner
    public final SELF duplicate() {
        return create(address, container, position, capacity);
    }

    // factory method
    protected abstract SELF create(int address, ByteBuffer container, int position, int capacity);

    // Alt sınıfın doldurduğu diğer adım: bir elemanın byte cinsinden boyutu (yaratma yapmaz, factory method değildir)
    public abstract int sizeof();

    protected int elementAddress(int index) {
        if (index < 0 || index >= capacity) {
            throw new IndexOutOfBoundsException("index: " + index);
        }
        return address + index * sizeof();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[address=" + address + ", position=" + position
                + ", capacity=" + capacity + "]";
    }
}

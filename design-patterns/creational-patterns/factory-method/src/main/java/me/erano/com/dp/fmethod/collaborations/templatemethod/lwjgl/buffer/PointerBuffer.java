package me.erano.com.dp.fmethod.collaborations.templatemethod.lwjgl.buffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

// ConcreteCreator ve ConcreteProduct -> org.lwjgl.PointerBuffer
// Bellek adresleri tutar
public class PointerBuffer extends CustomBuffer<PointerBuffer> {

    // Gerçekte 32 bit JVM'de 4, 64 bit JVM'de 8
    private static final int POINTER_SIZE = 8;

    private PointerBuffer(int address, ByteBuffer container, int position, int capacity) {
        super(address, container, position, capacity);
    }

    public static PointerBuffer allocate(int capacity) {
        ByteBuffer container = ByteBuffer.allocateDirect(capacity * POINTER_SIZE).order(ByteOrder.nativeOrder());
        return new PointerBuffer(0, container, 0, capacity);
    }

    @Override
    protected PointerBuffer create(int address, ByteBuffer container, int position, int capacity) {
        return new PointerBuffer(address, container, position, capacity);
    }

    @Override
    public int sizeof() {
        return POINTER_SIZE;
    }

    public long get(int index) {
        return container.getLong(elementAddress(index));
    }

    public PointerBuffer put(long value) {
        container.putLong(elementAddress(position), value);
        position++;
        return this;
    }

    public PointerBuffer put(int index, long value) {
        container.putLong(elementAddress(index), value);
        return this;
    }
}

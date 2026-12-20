package me.erano.com.dp.fmethod.collaborations.templatemethod.lwjgl.buffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

// ConcreteCreator ve ConcreteProduct -> org.lwjgl.CLongBuffer
// C dilindeki long değerlerini tutar
public class CLongBuffer extends CustomBuffer<CLongBuffer> {

    // Gerçekte platforma göre değişir: Windows'ta 4, 64 bit Linux ve macOS'ta 8. Fark görünsün diye 4 seçildi.
    private static final int CLONG_SIZE = 4;

    private CLongBuffer(int address, ByteBuffer container, int position, int capacity) {
        super(address, container, position, capacity);
    }

    public static CLongBuffer allocate(int capacity) {
        ByteBuffer container = ByteBuffer.allocateDirect(capacity * CLONG_SIZE).order(ByteOrder.nativeOrder());
        return new CLongBuffer(0, container, 0, capacity);
    }

    @Override
    protected CLongBuffer create(int address, ByteBuffer container, int position, int capacity) {
        return new CLongBuffer(address, container, position, capacity);
    }

    @Override
    public int sizeof() {
        return CLONG_SIZE;
    }

    public long get(int index) {
        return container.getInt(elementAddress(index));
    }

    public CLongBuffer put(long value) {
        container.putInt(elementAddress(position), (int) value);
        position++;
        return this;
    }

    public CLongBuffer put(int index, long value) {
        container.putInt(elementAddress(index), (int) value);
        return this;
    }
}

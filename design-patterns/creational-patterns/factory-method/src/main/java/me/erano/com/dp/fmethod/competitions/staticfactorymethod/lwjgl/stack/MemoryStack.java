package me.erano.com.dp.fmethod.competitions.staticfactorymethod.lwjgl.stack;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

// org.lwjgl.system.MemoryStack -> C'deki stack gibi, kısa ömürlü native bellek için
// push() ile çerçeve açılır, pop() ile o çerçevede ayrılan her şey tek seferde geri verilir.
//
// Neden Factory Method değil: hangi sınıfın yaratılacağına alt sınıf değil, metodun kendisi ayara bakıp karar verir.
// create() static'tir, override edilemez. DebugMemoryStack private'tır, client varlığını bilmez.
public class MemoryStack implements AutoCloseable {

    private final ByteBuffer container;
    private int pointer;
    private int[] frames = new int[8];
    protected int frameIndex;

    protected MemoryStack(ByteBuffer container) {
        this.container = container;
        this.pointer = container.capacity(); // yukarıdan aşağıya doğru dolar
    }

    // static factory method
    // Constructor'ın yapamayacağı iki şey: alt sınıf dönebilir ve belleği önceden ayırabilir
    public static MemoryStack create(int capacity) {
        ByteBuffer buffer = ByteBuffer.allocateDirect(capacity);
        return Configuration.DEBUG_STACK.get(false)
                ? new DebugMemoryStack(buffer)
                : new MemoryStack(buffer);
    }

    public MemoryStack push() {
        if (frameIndex == frames.length) {
            frames = Arrays.copyOf(frames, frames.length * 3 / 2);
        }
        frames[frameIndex++] = pointer;
        return this;
    }

    public MemoryStack pop() {
        pointer = frames[--frameIndex];
        return this;
    }

    // try-with-resources -> pop() unutulamaz
    @Override
    public void close() {
        pop();
    }

    // Sadeleştirme: gerçekte adres hizalaması (alignment) da yapılır
    public ByteBuffer malloc(int size) {
        if (size > pointer) {
            throw new OutOfMemoryError("Out of stack space.");
        }
        pointer -= size;
        return container.slice(pointer, size).order(ByteOrder.nativeOrder());
    }

    public int getPointer() {
        return pointer;
    }

    // push() ile pop() farklı metotlardan çağrılırsa uyarır
    private static class DebugMemoryStack extends MemoryStack {

        private String[] debugFrames = new String[8];

        DebugMemoryStack(ByteBuffer container) {
            super(container);
        }

        @Override
        public MemoryStack push() {
            if (frameIndex == debugFrames.length) {
                debugFrames = Arrays.copyOf(debugFrames, debugFrames.length * 3 / 2);
            }
            debugFrames[frameIndex] = callerMethod();
            return super.push();
        }

        @Override
        public MemoryStack pop() {
            String pushed = debugFrames[frameIndex - 1];
            String popped = callerMethod();
            if (!popped.equals(pushed)) {
                System.out.println("  [LWJGL] Asymmetric pop detected: PUSHED: " + pushed + " POPPED: " + popped);
            }
            debugFrames[frameIndex - 1] = null;
            return super.pop();
        }

        // try-with-resources'ta kontrole gerek yoktur
        @Override
        public void close() {
            debugFrames[frameIndex - 1] = null;
            super.pop();
        }

        // MemoryStack'in dışındaki ilk metot
        private static String callerMethod() {
            return StackWalker.getInstance().walk(stack -> stack
                    .filter(frame -> !frame.getClassName().startsWith(MemoryStack.class.getName()))
                    .findFirst()
                    .map(StackWalker.StackFrame::getMethodName)
                    .orElse("?"));
        }
    }
}

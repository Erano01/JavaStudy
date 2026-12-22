package me.erano.com.dp.fmethod.competitions.staticfactorymethod.lwjgl.stack;

// Client -> hangi MemoryStack'i kullandığını bilmez
public class FrameRenderer {

    private final MemoryStack stack;

    public FrameRenderer(MemoryStack stack) {
        this.stack = stack;
    }

    // Doğru kullanım
    public void render() {
        try (MemoryStack frame = stack.push()) {
            frame.malloc(16).putFloat(0, 1f);
            System.out.println("  in frame, pointer: " + frame.getPointer());
        }
        System.out.println("  after frame, pointer: " + stack.getPointer());
    }

    // Hatalı kullanım: push ve pop farklı metotlarda
    public void begin() {
        stack.push();
    }

    public void end() {
        stack.pop();
    }
}

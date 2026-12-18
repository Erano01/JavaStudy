package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products;

// ConcreteProduct -> sun.nio.fs.UnixFileAttributeViews.Basic
public class LinuxBasicFileAttributeView implements BasicFileAttributeView {

    private final String path;

    public LinuxBasicFileAttributeView(String path) {
        this.path = path;
    }

    @Override
    public long size() {
        System.out.println("[Linux] stat " + path);
        return 1024L; // simülasyon
    }
}

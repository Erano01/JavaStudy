package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products;

// ConcreteProduct -> sun.nio.fs.UnixFileAttributeViews.Posix
public class LinuxPosixFileAttributeView implements PosixFileAttributeView {

    private final String path;

    public LinuxPosixFileAttributeView(String path) {
        this.path = path;
    }

    @Override
    public String permissions() {
        System.out.println("[Linux] stat (mode) " + path);
        return "rw-r--r--"; // simülasyon
    }
}

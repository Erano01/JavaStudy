package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products;

// ConcreteProduct -> sun.nio.fs.FileOwnerAttributeViewImpl (Posix view üzerinden)
public class LinuxFileOwnerAttributeView implements FileOwnerAttributeView {

    private final String path;

    public LinuxFileOwnerAttributeView(String path) {
        this.path = path;
    }

    @Override
    public String getOwner() {
        System.out.println("[Linux] uid -> user name " + path);
        return "erano"; // simülasyon
    }
}

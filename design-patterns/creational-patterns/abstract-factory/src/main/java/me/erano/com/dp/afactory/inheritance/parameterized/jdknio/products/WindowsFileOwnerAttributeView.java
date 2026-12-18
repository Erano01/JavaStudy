package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products;

// ConcreteProduct -> sun.nio.fs.FileOwnerAttributeViewImpl (Acl view üzerinden)
public class WindowsFileOwnerAttributeView implements FileOwnerAttributeView {

    private final String path;

    public WindowsFileOwnerAttributeView(String path) {
        this.path = path;
    }

    @Override
    public String getOwner() {
        System.out.println("[Windows] SID -> account name " + path);
        return "DESKTOP\\erano"; // simülasyon
    }
}

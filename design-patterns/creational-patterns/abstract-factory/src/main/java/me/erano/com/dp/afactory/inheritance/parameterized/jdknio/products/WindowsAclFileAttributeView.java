package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products;

// ConcreteProduct -> sun.nio.fs.WindowsAclFileAttributeView
public class WindowsAclFileAttributeView implements AclFileAttributeView {

    private final String path;

    public WindowsAclFileAttributeView(String path) {
        this.path = path;
    }

    @Override
    public String getAcl() {
        System.out.println("[Windows] GetFileSecurity " + path);
        return "erano:ALLOW:READ_DATA/WRITE_DATA"; // simülasyon
    }
}

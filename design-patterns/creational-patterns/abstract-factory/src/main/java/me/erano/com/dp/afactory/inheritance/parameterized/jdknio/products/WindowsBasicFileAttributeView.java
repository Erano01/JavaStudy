package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products;

// ConcreteProduct -> sun.nio.fs.WindowsFileAttributeViews.Basic
public class WindowsBasicFileAttributeView implements BasicFileAttributeView {

    private final String path;

    public WindowsBasicFileAttributeView(String path) {
        this.path = path;
    }

    @Override
    public long size() {
        System.out.println("[Windows] GetFileInformationByHandle " + path);
        return 1024L; // simülasyon
    }
}

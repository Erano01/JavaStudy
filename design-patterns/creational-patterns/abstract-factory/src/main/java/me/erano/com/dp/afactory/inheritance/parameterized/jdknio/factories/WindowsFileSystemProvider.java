package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.factories;

import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.AclFileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.BasicFileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.FileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.FileOwnerAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.WindowsAclFileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.WindowsBasicFileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.WindowsFileOwnerAttributeView;

// ConcreteFactory -> sun.nio.fs.WindowsFileSystemProvider
public class WindowsFileSystemProvider extends FileSystemProvider {

    // Class nesneleri switch'te kullanılamadığı için (Java 8) seçim if ile yapılır, JDK da böyle yapar.
    @Override
    public <V extends FileAttributeView> V getFileAttributeView(String path, Class<V> type) {
        if (type == BasicFileAttributeView.class) {
            return type.cast(new WindowsBasicFileAttributeView(path));
        }
        if (type == FileOwnerAttributeView.class) {
            return type.cast(new WindowsFileOwnerAttributeView(path));
        }
        if (type == AclFileAttributeView.class) {
            return type.cast(new WindowsAclFileAttributeView(path));
        }
        return null; // örn. PosixFileAttributeView
    }
}

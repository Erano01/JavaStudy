package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.factories;

import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.BasicFileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.FileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.FileOwnerAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.LinuxBasicFileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.LinuxFileOwnerAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.LinuxPosixFileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.PosixFileAttributeView;

// ConcreteFactory -> sun.nio.fs.LinuxFileSystemProvider
public class LinuxFileSystemProvider extends FileSystemProvider {

    // Class nesneleri switch'te kullanılamadığı için (Java 8) seçim if ile yapılır, JDK da böyle yapar.
    @Override
    public <V extends FileAttributeView> V getFileAttributeView(String path, Class<V> type) {
        if (type == BasicFileAttributeView.class) {
            return type.cast(new LinuxBasicFileAttributeView(path));
        }
        if (type == FileOwnerAttributeView.class) {
            return type.cast(new LinuxFileOwnerAttributeView(path));
        }
        if (type == PosixFileAttributeView.class) {
            return type.cast(new LinuxPosixFileAttributeView(path));
        }
        return null; // örn. AclFileAttributeView
    }
}

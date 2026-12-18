package me.erano.com.dp.afactory.inheritance.parameterized.jdknio;

import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.factories.FileSystemProvider;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.AclFileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.BasicFileAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.FileOwnerAttributeView;
import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.PosixFileAttributeView;

// Client -> gerçekte java.nio.file.Files.getFileAttributeView(path, type) üzerinden çağırır.
// Sadece FileSystemProvider'ı ve view arayüzlerini bilir, hangi işletim sisteminde çalıştığını bilmez.
public class FileInspector {

    private final FileSystemProvider provider;

    public FileInspector(FileSystemProvider provider) {
        this.provider = provider;
    }

    public void inspect(String path) {
        System.out.println("size: " + provider.getFileAttributeView(path, BasicFileAttributeView.class).size());
        System.out.println("owner: " + provider.getFileAttributeView(path, FileOwnerAttributeView.class).getOwner());

        // make(kind)'ın bedeli: desteklenmeyen ürün derleme hatası vermez, çalışma zamanında null gelir.
        PosixFileAttributeView posix = provider.getFileAttributeView(path, PosixFileAttributeView.class);
        System.out.println("permissions: " + (posix == null ? "not supported" : posix.permissions()));

        AclFileAttributeView acl = provider.getFileAttributeView(path, AclFileAttributeView.class);
        System.out.println("acl: " + (acl == null ? "not supported" : acl.getAcl()));
    }
}

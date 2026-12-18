package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.factories;

import me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products.FileAttributeView;

// AbstractFactory -> java.nio.file.spi.FileSystemProvider
// Parameterized make(kind): kind = istenen view'ın Class'ı.
// String yerine Class<V> kullanıldığı için client sonucu cast etmeden doğru tipte alır.
public abstract class FileSystemProvider {

    // Desteklenmeyen tür için null döner: her aile her ürünü üretmek zorunda değildir.
    public abstract <V extends FileAttributeView> V getFileAttributeView(String path, Class<V> type);
}

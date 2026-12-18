package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products;

// AbstractProduct -> java.nio.file.attribute.PosixFileAttributeView
// Sadece Unix/Linux ailesinde vardır.
public interface PosixFileAttributeView extends FileAttributeView {

    String permissions();
}

package me.erano.com.dp.afactory.inheritance.parameterized.jdknio.products;

// AbstractProduct -> java.nio.file.attribute.AclFileAttributeView
// Bu örnekte sadece Windows ailesinde vardır.
public interface AclFileAttributeView extends FileAttributeView {

    String getAcl();
}

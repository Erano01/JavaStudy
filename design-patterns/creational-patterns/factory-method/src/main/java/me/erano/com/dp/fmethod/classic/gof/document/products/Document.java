package me.erano.com.dp.fmethod.classic.gof.document.products;

// Product
public abstract class Document {

    public abstract void open();

    public abstract void close();

    public void save() {
        System.out.println(getClass().getSimpleName() + " saved");
    }

    public void revert() {
        System.out.println(getClass().getSimpleName() + " reverted");
    }
}

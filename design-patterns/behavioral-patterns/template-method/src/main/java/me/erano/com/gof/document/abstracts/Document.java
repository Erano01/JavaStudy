package me.erano.com.gof.document.abstracts;

// AbstractClass
public abstract class Document {

    private final String name;

    protected Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void open() {
        System.out.println("Opening " + name);
    }

    public void close() {
        System.out.println("Closing " + name);
    }

    // primitive operation -> belgenin nasıl okunacağını alt sınıf bilir
    protected abstract void doRead();
}

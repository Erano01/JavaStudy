package me.erano.com.gof.document;

// ConcreteClass
public class DrawDocument extends Document {

    public DrawDocument(String name) {
        super(name);
    }

    @Override
    protected void doRead() {
        System.out.println("Reading shapes from " + getName());
    }
}

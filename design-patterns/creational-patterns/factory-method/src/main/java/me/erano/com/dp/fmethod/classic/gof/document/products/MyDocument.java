package me.erano.com.dp.fmethod.classic.gof.document.products;

// ConcreteProduct
public class MyDocument extends Document {

    @Override
    public void open() {
        System.out.println("MyDocument opened");
    }

    @Override
    public void close() {
        System.out.println("MyDocument closed");
    }
}

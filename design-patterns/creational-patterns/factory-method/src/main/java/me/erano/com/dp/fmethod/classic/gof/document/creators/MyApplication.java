package me.erano.com.dp.fmethod.classic.gof.document.creators;

import me.erano.com.dp.fmethod.classic.gof.document.products.Document;
import me.erano.com.dp.fmethod.classic.gof.document.products.MyDocument;

// ConcreteCreator
public class MyApplication extends Application {

    @Override
    protected Document createDocument() {
        return new MyDocument();
    }
}

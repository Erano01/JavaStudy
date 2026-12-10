package me.erano.com.gof.document.concretes;

import me.erano.com.gof.document.abstracts.Application;
import me.erano.com.gof.document.abstracts.Document;

// ConcreteClass
public class DrawApplication extends Application {

    @Override
    protected boolean canOpenDocument(String name) {
        return name.endsWith(".draw");
    }

    @Override
    protected Document doCreateDocument(String name) {
        return new DrawDocument(name);
    }

    @Override
    protected void aboutToOpenDocument(Document document) {
        System.out.println("Preparing canvas for " + document.getName());
    }
}

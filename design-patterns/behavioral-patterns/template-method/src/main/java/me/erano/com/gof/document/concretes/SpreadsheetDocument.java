package me.erano.com.gof.document.concretes;

import me.erano.com.gof.document.abstracts.Document;

// ConcreteClass
public class SpreadsheetDocument extends Document {

    public SpreadsheetDocument(String name) {
        super(name);
    }

    @Override
    protected void doRead() {
        System.out.println("Reading cells from " + getName());
    }
}

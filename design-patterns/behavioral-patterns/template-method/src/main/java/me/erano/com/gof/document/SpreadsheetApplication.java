package me.erano.com.gof.document;

// ConcreteClass
public class SpreadsheetApplication extends Application {

    @Override
    protected boolean canOpenDocument(String name) {
        return name.endsWith(".sheet");
    }

    @Override
    protected Document doCreateDocument(String name) {
        return new SpreadsheetDocument(name);
    }
}

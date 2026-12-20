package me.erano.com.dp.fmethod.classic.gof.document.creators;

import java.util.ArrayList;
import java.util.List;

import me.erano.com.dp.fmethod.classic.gof.document.products.Document;

// Creator -> Document'in ne zaman yaratılacağını bilir, hangi tipte olacağını bilmez
public abstract class Application {

    private final List<Document> docs = new ArrayList<>();

    // factory method
    protected abstract Document createDocument();

    // Template Method: adımlar sabit, yaratma adımı alt sınıfta
    public void newDocument() {
        Document doc = createDocument();
        docs.add(doc);
        doc.open();
    }

    // Kitap bu bölümde gövdesini vermez. Template Method bölümündeki (s. 325-326) halinin sadeleştirilmişi.
    public void openDocument(String name) {
        System.out.println("Opening " + name);
        Document doc = createDocument();
        docs.add(doc);
        doc.open();
    }
}

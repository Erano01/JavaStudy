package me.erano.com.gof.document.abstracts;

import java.util.ArrayList;
import java.util.List;

// AbstractClass
public abstract class Application {

    private final List<Document> documents = new ArrayList<>();

    // template method -> adımların sırası sabittir, override edilmesin diye final
    public final void openDocument(String name) {
        if (!canOpenDocument(name)) {
            System.out.println("Cannot open " + name);
            return;
        }
        Document document = doCreateDocument(name);
        if (document != null) {
            documents.add(document);
            aboutToOpenDocument(document);
            document.open();
            document.doRead();
        }
    }

    // primitive operation
    protected abstract boolean canOpenDocument(String name);

    // primitive operation (aynı zamanda factory method)
    protected abstract Document doCreateDocument(String name);

    // hook operation -> varsayılan olarak bir şey yapmaz, isteyen override eder
    protected void aboutToOpenDocument(Document document) {
    }
}

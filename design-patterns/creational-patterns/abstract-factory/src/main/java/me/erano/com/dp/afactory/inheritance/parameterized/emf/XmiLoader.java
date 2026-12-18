package me.erano.com.dp.afactory.inheritance.parameterized.emf;

import me.erano.com.dp.afactory.inheritance.parameterized.emf.factories.EFactory;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.products.EObject;

// Client -> EMF'in XMI dosyasından model yükleyen kısmı (XMIResource)
// Somut sınıfları bilmez: tip adı dosyadan gelir, nesneyi EFactory yaratır.
public class XmiLoader {

    private final EFactory factory;

    public XmiLoader(EFactory factory) {
        this.factory = factory;
    }

    // Örn: <Book title="Suç ve Ceza" /> -> load("Book", "title", "Suç ve Ceza")
    public EObject load(String typeName, String feature, String value) {
        EClass eClass = LibraryPackage.getEClassifier(typeName);
        EObject object = factory.create(eClass);
        object.eSet(feature, value);
        return object;
    }
}

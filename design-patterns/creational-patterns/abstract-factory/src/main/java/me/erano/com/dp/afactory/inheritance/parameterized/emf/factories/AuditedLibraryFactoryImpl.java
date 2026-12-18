package me.erano.com.dp.afactory.inheritance.parameterized.emf.factories;

import me.erano.com.dp.afactory.inheritance.parameterized.emf.EClass;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.LibraryPackage;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.products.AuditedBookImpl;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.products.AuditedWriterImpl;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.products.EObject;

// ConcreteFactory -> üretilen factory'nin yerine konan özel factory
// Not: EMF'te factory değiştirilebilir, ama "Audited" ailesi bu örnek için uyduruldu, EMF ile gelmez.
public class AuditedLibraryFactoryImpl implements EFactory {

    @Override
    public EObject create(EClass eClass) {
        switch (eClass.getClassifierID()) {
            case LibraryPackage.BOOK:
                return new AuditedBookImpl();
            case LibraryPackage.WRITER:
                return new AuditedWriterImpl();
            default:
                throw new IllegalArgumentException(
                        "The class '" + eClass.getName() + "' is not a valid classifier");
        }
    }
}

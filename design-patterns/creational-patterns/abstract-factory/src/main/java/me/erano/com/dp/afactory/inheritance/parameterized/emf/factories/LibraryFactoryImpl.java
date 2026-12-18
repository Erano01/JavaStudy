package me.erano.com.dp.afactory.inheritance.parameterized.emf.factories;

import me.erano.com.dp.afactory.inheritance.parameterized.emf.EClass;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.LibraryPackage;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.products.BookImpl;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.products.WriterImpl;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.products.EObject;

// ConcreteFactory -> EMF'in modelden ürettiği factory
// androidappcompat'tan farkı: switch ortak bir üst sınıfta değil, her ConcreteFactory'nin kendi içindedir.
public class LibraryFactoryImpl implements EFactory {

    @Override
    public EObject create(EClass eClass) {
        switch (eClass.getClassifierID()) {
            case LibraryPackage.BOOK:
                return new BookImpl();
            case LibraryPackage.WRITER:
                return new WriterImpl();
            default:
                throw new IllegalArgumentException(
                        "The class '" + eClass.getName() + "' is not a valid classifier");
        }
    }
}

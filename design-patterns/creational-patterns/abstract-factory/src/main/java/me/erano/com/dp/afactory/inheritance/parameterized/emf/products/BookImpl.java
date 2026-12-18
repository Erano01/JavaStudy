package me.erano.com.dp.afactory.inheritance.parameterized.emf.products;

import me.erano.com.dp.afactory.inheritance.parameterized.emf.EClass;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.LibraryPackage;

// ConcreteProduct -> EMF'in ürettiği varsayılan gerçekleştirme
public class BookImpl implements Book {

    private String title;

    @Override
    public EClass eClass() {
        return LibraryPackage.BOOK_CLASS;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public void eSet(String feature, Object value) {
        if (!feature.equals("title")) {
            throw new IllegalArgumentException("The feature '" + feature + "' is not a valid feature");
        }
        this.title = (String) value;
    }

    @Override
    public String toString() {
        return "BookImpl(title: " + title + ")";
    }
}

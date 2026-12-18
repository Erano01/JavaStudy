package me.erano.com.dp.afactory.inheritance.parameterized.emf.products;

import me.erano.com.dp.afactory.inheritance.parameterized.emf.EClass;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.LibraryPackage;

// ConcreteProduct -> EMF'in ürettiği varsayılan gerçekleştirme
public class WriterImpl implements Writer {

    private String name;

    @Override
    public EClass eClass() {
        return LibraryPackage.WRITER_CLASS;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void eSet(String feature, Object value) {
        if (!feature.equals("name")) {
            throw new IllegalArgumentException("The feature '" + feature + "' is not a valid feature");
        }
        this.name = (String) value;
    }

    @Override
    public String toString() {
        return "WriterImpl(name: " + name + ")";
    }
}

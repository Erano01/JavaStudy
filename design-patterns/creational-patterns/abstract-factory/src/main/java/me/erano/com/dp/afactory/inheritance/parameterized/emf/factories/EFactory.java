package me.erano.com.dp.afactory.inheritance.parameterized.emf.factories;

import me.erano.com.dp.afactory.inheritance.parameterized.emf.EClass;
import me.erano.com.dp.afactory.inheritance.parameterized.emf.products.EObject;

// AbstractFactory -> org.eclipse.emf.ecore.EFactory
// Parameterized make(kind): kind = EClass. Modele yeni bir sınıf eklense de bu arayüz değişmez.
public interface EFactory {

    EObject create(EClass eClass);
}

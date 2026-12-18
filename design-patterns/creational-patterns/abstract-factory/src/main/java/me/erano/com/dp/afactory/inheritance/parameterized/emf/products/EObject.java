package me.erano.com.dp.afactory.inheritance.parameterized.emf.products;

import me.erano.com.dp.afactory.inheritance.parameterized.emf.EClass;

// AbstractProduct'ların ortak tipi -> org.eclipse.emf.ecore.EObject
public interface EObject {

    EClass eClass();

    // Alanlara adıyla erişim: genel araçlar (XMI yükleyici, editör) Book ya da Writer tipini bilmeden çalışabilir.
    void eSet(String feature, Object value);
}

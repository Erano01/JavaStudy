package me.erano.com.dp.afactory.inheritance.parameterized.emf;

// org.eclipse.emf.ecore.EClass -> modeldeki bir sınıfın tanımı. make(kind)'daki "kind" budur.
public final class EClass {

    private final int classifierID;
    private final String name;

    public EClass(int classifierID, String name) {
        this.classifierID = classifierID;
        this.name = name;
    }

    public int getClassifierID() {
        return classifierID;
    }

    public String getName() {
        return name;
    }
}

package me.erano.com.dp.afactory.inheritance.parameterized.emf;

// EMF'in modelden ürettiği EPackage -> modelde hangi sınıflar (EClass) olduğunu tutar.
public final class LibraryPackage {

    public static final int BOOK = 0;
    public static final int WRITER = 1;

    public static final EClass BOOK_CLASS = new EClass(BOOK, "Book");
    public static final EClass WRITER_CLASS = new EClass(WRITER, "Writer");

    private LibraryPackage() {
    }

    public static EClass getEClassifier(String name) {
        switch (name) {
            case "Book":
                return BOOK_CLASS;
            case "Writer":
                return WRITER_CLASS;
            default:
                throw new IllegalArgumentException("Class '" + name + "' not found");
        }
    }
}

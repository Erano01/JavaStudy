package me.erano.com.dp.fmethod.classic.gof.lazyinitialization.creators;

import me.erano.com.dp.fmethod.classic.gof.lazyinitialization.products.Product;

// Creator
// Factory method constructor'da çağrılmaz: C++'ta alt sınıfın metodu henüz devrede değildir.
// Java'da alt sınıfın metodu çalışır ama alt sınıfın field'ları henüz atanmamıştır.
public abstract class Creator {

    private Product product;

    // Product ilk istendiğinde yaratılır (thread-safe değildir)
    public Product getProduct() {
        if (product == null) {
            product = createProduct();
        }
        return product;
    }

    // factory method
    protected abstract Product createProduct();
}

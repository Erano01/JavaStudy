package me.erano.com.dp.fmethod.classic.parameterized.gof.creators;

import me.erano.com.dp.fmethod.classic.parameterized.gof.products.MyProduct;
import me.erano.com.dp.fmethod.classic.parameterized.gof.products.Product;
import me.erano.com.dp.fmethod.classic.parameterized.gof.products.ProductId;
import me.erano.com.dp.fmethod.classic.parameterized.gof.products.TheirProduct;
import me.erano.com.dp.fmethod.classic.parameterized.gof.products.YourProduct;

// ConcreteCreator -> MINE ile YOURS'u bilerek yer değiştirir, THEIRS'ı ekler
public class MyCreator extends Creator {

    @Override
    public Product create(ProductId id) {
        if (id == ProductId.YOURS) {
            return new MyProduct();
        }
        if (id == ProductId.MINE) {
            return new YourProduct();
        }
        if (id == ProductId.THEIRS) {
            return new TheirProduct();
        }
        return super.create(id); // diğerlerini üst sınıfa bırakır
    }
}

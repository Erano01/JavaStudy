package me.erano.com.dp.fmethod.classic.parameterized.gof.creators;

import me.erano.com.dp.fmethod.classic.parameterized.gof.products.MyProduct;
import me.erano.com.dp.fmethod.classic.parameterized.gof.products.Product;
import me.erano.com.dp.fmethod.classic.parameterized.gof.products.ProductId;
import me.erano.com.dp.fmethod.classic.parameterized.gof.products.YourProduct;

// Creator
public class Creator {

    // Parametreli factory method. Tanımadığı id için null döner (kitapta return 0)
    public Product create(ProductId id) {
        if (id == ProductId.MINE) {
            return new MyProduct();
        }
        if (id == ProductId.YOURS) {
            return new YourProduct();
        }
        return null;
    }
}

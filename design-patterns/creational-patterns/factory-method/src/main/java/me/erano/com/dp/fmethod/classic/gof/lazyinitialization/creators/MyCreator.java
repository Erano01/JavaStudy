package me.erano.com.dp.fmethod.classic.gof.lazyinitialization.creators;

import me.erano.com.dp.fmethod.classic.gof.lazyinitialization.products.MyProduct;
import me.erano.com.dp.fmethod.classic.gof.lazyinitialization.products.Product;

// ConcreteCreator
public class MyCreator extends Creator {

    @Override
    protected Product createProduct() {
        System.out.println("MyProduct created");
        return new MyProduct();
    }
}

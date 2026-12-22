package me.erano.com.dp.fmethod.collaborations.supplier.commonslang.concurrent.creators;

import me.erano.com.dp.fmethod.collaborations.supplier.commonslang.concurrent.products.ComplexObject;

// ConcreteCreator -> LazyInitializer javadoc'undaki örnek
// 3.13'e kadar tek yol buydu, 3.14'te de çalışır: override edilen factory method supplier'ın yerine geçer.
public class ComplexObjectInitializer extends LazyInitializer<ComplexObject> {

    @Override
    protected ComplexObject initialize() {
        return new ComplexObject();
    }
}

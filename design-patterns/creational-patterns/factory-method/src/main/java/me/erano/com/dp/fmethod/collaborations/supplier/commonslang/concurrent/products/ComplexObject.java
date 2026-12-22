package me.erano.com.dp.fmethod.collaborations.supplier.commonslang.concurrent.products;

// Product -> LazyInitializer javadoc'undaki örnek: yaratması pahalı, belki hiç gerekmeyecek bir nesne
public class ComplexObject {

    public ComplexObject() {
        System.out.println("  creating ComplexObject (expensive)");
    }
}

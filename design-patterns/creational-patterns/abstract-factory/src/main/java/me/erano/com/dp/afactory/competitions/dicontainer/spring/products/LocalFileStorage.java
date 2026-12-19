package me.erano.com.dp.afactory.competitions.dicontainer.spring.products;

// ConcreteProduct (local ailesi)
public class LocalFileStorage implements FileStorage {

    @Override
    public String save(String fileName) {
        return "file:///tmp/invoices/" + fileName;
    }
}

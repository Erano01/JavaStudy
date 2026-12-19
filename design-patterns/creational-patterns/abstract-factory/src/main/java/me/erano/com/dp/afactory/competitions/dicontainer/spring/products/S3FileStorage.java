package me.erano.com.dp.afactory.competitions.dicontainer.spring.products;

// ConcreteProduct (AWS ailesi)
public class S3FileStorage implements FileStorage {

    @Override
    public String save(String fileName) {
        return "s3://invoices/" + fileName;
    }
}

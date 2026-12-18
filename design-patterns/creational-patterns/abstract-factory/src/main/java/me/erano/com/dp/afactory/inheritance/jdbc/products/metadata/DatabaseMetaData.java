package me.erano.com.dp.afactory.inheritance.jdbc.products.metadata;

// AbstractProduct -> java.sql.DatabaseMetaData
public interface DatabaseMetaData {

    String getDatabaseProductName();

    String getURL();

    // Tablo/kolon isimlerini quote'lamak için kullanılan karakter.
    String getIdentifierQuoteString();
}

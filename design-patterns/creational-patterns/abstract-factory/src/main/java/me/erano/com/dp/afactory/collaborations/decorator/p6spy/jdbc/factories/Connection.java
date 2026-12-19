package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.factories;

import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.metadata.DatabaseMetaData;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement.PreparedStatement;

// AbstractFactory -> java.sql.Connection
// JDBC'de Connection, o veritabanına ait ürün ailesini (PreparedStatement, DatabaseMetaData,
// CallableStatement, Array, Blob...) yaratan arayüzdür. Burada sadece iki ürün simüle ediliyor.
// Client (ör. Spring JdbcTemplate) sadece bu arayüzü bilir, hangi sürücünün çalıştığını bilmez.
public interface Connection extends AutoCloseable {

    PreparedStatement prepareStatement(String sql);

    DatabaseMetaData getMetaData();

    @Override
    void close();
}

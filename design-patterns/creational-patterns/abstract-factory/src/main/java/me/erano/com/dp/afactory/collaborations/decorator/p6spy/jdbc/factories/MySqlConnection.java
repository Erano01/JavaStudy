package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.factories;

import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.metadata.DatabaseMetaData;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.metadata.MySqlDatabaseMetaData;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement.MySqlPreparedStatement;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement.PreparedStatement;

// ConcreteFactory -> com.mysql.cj.jdbc.ConnectionImpl (MySQL Connector/J)
public class MySqlConnection implements Connection {

    private final String url;

    public MySqlConnection(String url) {
        this.url = url;
        System.out.println("[Connector/J] connected to " + url);
    }

    @Override
    public PreparedStatement prepareStatement(String sql) {
        return new MySqlPreparedStatement(sql);
    }

    @Override
    public DatabaseMetaData getMetaData() {
        return new MySqlDatabaseMetaData(url);
    }

    @Override
    public void close() {
        System.out.println("[Connector/J] connection closed");
    }
}

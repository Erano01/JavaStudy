package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.factories;

import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.metadata.DatabaseMetaData;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.metadata.PgDatabaseMetaData;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement.PgPreparedStatement;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement.PreparedStatement;

// ConcreteFactory -> org.postgresql.jdbc.PgConnection (PostgreSQL JDBC sürücüsü, pgjdbc)
public class PgConnection implements Connection {

    private final String url;

    public PgConnection(String url) {
        this.url = url;
        System.out.println("[pgjdbc] connected to " + url);
    }

    @Override
    public PreparedStatement prepareStatement(String sql) {
        return new PgPreparedStatement(sql);
    }

    @Override
    public DatabaseMetaData getMetaData() {
        return new PgDatabaseMetaData(url);
    }

    @Override
    public void close() {
        System.out.println("[pgjdbc] connection closed");
    }
}

package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.metadata;

// ConcreteProduct -> com.mysql.cj.jdbc.DatabaseMetaData
public class MySqlDatabaseMetaData implements DatabaseMetaData {

    private final String url;

    public MySqlDatabaseMetaData(String url) {
        this.url = url;
    }

    @Override
    public String getDatabaseProductName() {
        return "MySQL";
    }

    @Override
    public String getURL() {
        return url;
    }

    @Override
    public String getIdentifierQuoteString() {
        return "`"; // MySQL backtick kullanır: `user`
    }
}

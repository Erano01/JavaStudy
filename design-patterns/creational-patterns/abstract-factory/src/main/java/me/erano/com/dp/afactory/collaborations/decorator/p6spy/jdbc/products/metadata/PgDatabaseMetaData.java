package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.metadata;

// ConcreteProduct -> org.postgresql.jdbc.PgDatabaseMetaData
public class PgDatabaseMetaData implements DatabaseMetaData {

    private final String url;

    public PgDatabaseMetaData(String url) {
        this.url = url;
    }

    @Override
    public String getDatabaseProductName() {
        return "PostgreSQL";
    }

    @Override
    public String getURL() {
        return url;
    }

    @Override
    public String getIdentifierQuoteString() {
        return "\""; // SQL standardı: "user"
    }
}

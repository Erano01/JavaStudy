package me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc;

import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.factories.Connection;
import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.products.metadata.DatabaseMetaData;
import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.products.statement.PreparedStatement;

// Client -> Spring JdbcTemplate'in yaptığı iş
// Sadece AbstractFactory (Connection) ve AbstractProduct'ları (PreparedStatement, DatabaseMetaData) bilir.
// Aynı kod PostgreSQL ve MySQL ile değişmeden çalışır.
// Metadata ve statement aynı Connection'dan geldiği için birbiriyle uyumludur: metadata'nın verdiği
// quote karakteri, statement'ın gönderildiği veritabanının anladığı karakterdir.
public class UserRepository {

    private final DataSource dataSource;

    public UserRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public int save(String name, String email, int age, boolean active) {
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            System.out.println("Database: " + metaData.getDatabaseProductName());

            // "user" PostgreSQL'de reserved word'dür, quote'lanmadan tablo adı olarak kullanılamaz.
            String quote = metaData.getIdentifierQuoteString();
            String table = quote + "user" + quote;

            PreparedStatement statement = connection.prepareStatement(
                    "INSERT INTO " + table + " (name, email, age, active) VALUES (?, ?, ?, ?)");
            statement.setString(1, name);
            statement.setString(2, email);
            statement.setInt(3, age);
            statement.setBoolean(4, active);
            return statement.executeUpdate();
        }
    }
}

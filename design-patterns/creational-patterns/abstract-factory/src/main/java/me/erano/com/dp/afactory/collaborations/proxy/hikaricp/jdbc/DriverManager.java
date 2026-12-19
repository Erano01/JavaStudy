package me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc;

import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.factories.Connection;
import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.factories.MySqlConnection;
import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.factories.PgConnection;

// java.sql.DriverManager'ın sadeleştirilmiş hali.
// GoF Collaborations: "Normalde çalışma zamanında tek bir ConcreteFactory örneği yaratılır."
// JDBC'de hangi ConcreteFactory'nin (Connection) yaratılacağına URL karar verir.
// Gerçekte bunu classpath'teki Driver'lar yapar; Spring Boot'ta da spring.datasource.url ayarı.
public final class DriverManager {

    private DriverManager() {
    }

    public static Connection getConnection(String url) {
        if (url.startsWith("jdbc:postgresql:")) {
            return new PgConnection(url);
        }
        if (url.startsWith("jdbc:mysql:")) {
            return new MySqlConnection(url);
        }
        throw new IllegalArgumentException("No suitable driver found for " + url);
    }
}

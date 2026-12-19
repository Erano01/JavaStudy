package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc;

import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.factories.Connection;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.factories.ConnectionWrapper;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.factories.MySqlConnection;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.factories.PgConnection;

// java.sql.DriverManager'ın sadeleştirilmiş hali.
// GoF Collaborations: "Normalde çalışma zamanında tek bir ConcreteFactory örneği yaratılır."
// JDBC'de hangi ConcreteFactory'nin (Connection) yaratılacağına URL karar verir.
// Gerçekte bunu classpath'teki Driver'lar yapar; Spring Boot'ta da spring.datasource.url ayarı.
public final class DriverManager {

    private DriverManager() {
    }

    public static Connection getConnection(String url) {
        // com.p6spy.engine.spy.P6SpyDriver: asıl sürücünün bağlantısını sarar.
        // Loglama sadece URL'e "p6spy:" eklenerek açılır, uygulama kodu değişmez.
        if (url.startsWith("jdbc:p6spy:")) {
            return new ConnectionWrapper(getConnection(url.replace("jdbc:p6spy:", "jdbc:")));
        }
        if (url.startsWith("jdbc:postgresql:")) {
            return new PgConnection(url);
        }
        if (url.startsWith("jdbc:mysql:")) {
            return new MySqlConnection(url);
        }
        throw new IllegalArgumentException("No suitable driver found for " + url);
    }
}

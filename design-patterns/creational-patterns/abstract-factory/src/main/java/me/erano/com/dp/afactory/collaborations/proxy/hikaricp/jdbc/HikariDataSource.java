package me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc;

import java.util.ArrayDeque;
import java.util.Deque;

import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.factories.Connection;
import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.factories.ProxyConnection;

// com.zaxxer.hikari.HikariDataSource -> fiziksel bağlantıları saklar, client'a proxy'lerini verir.
// Yeni bağlantı açmak pahalıdır (TCP, TLS, kimlik doğrulama), bu yüzden aynı bağlantı tekrar kullanılır.
// Sadeleştirme: tek thread içindir, boş bağlantı yoksa beklemez.
public class HikariDataSource implements DataSource, AutoCloseable {

    private final String url;
    private final int maximumPoolSize;
    private final Deque<Connection> idleConnections = new ArrayDeque<>();
    private int totalConnections;

    public HikariDataSource(String url, int maximumPoolSize) {
        this.url = url;
        this.maximumPoolSize = maximumPoolSize;
    }

    // Fiziksel bağlantı tekrar kullanılır, proxy ise her seferinde yenidir.
    @Override
    public Connection getConnection() {
        Connection physical = idleConnections.poll();
        if (physical == null) {
            if (totalConnections == maximumPoolSize) {
                throw new IllegalStateException("Connection is not available, total=" + totalConnections);
            }
            physical = DriverManager.getConnection(url);
            totalConnections++;
        }
        return new ProxyConnection(physical, idleConnections::push);
    }

    // Uygulama kapanırken boştaki fiziksel bağlantılar gerçekten kapatılır.
    @Override
    public void close() {
        idleConnections.forEach(Connection::close);
        idleConnections.clear();
    }
}

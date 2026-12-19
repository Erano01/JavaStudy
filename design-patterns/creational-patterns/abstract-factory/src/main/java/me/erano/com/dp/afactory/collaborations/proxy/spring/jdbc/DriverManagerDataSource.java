package me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc.factories.Connection;

// org.springframework.jdbc.datasource.DriverManagerDataSource -> her istekte hemen yeni bağlantı açar.
public class DriverManagerDataSource implements DataSource {

    private final String url;

    public DriverManagerDataSource(String url) {
        this.url = url;
    }

    @Override
    public Connection getConnection() {
        return DriverManager.getConnection(url);
    }
}

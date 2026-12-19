package me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc;

import java.lang.reflect.Proxy;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc.factories.Connection;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc.factories.LazyConnectionInvocationHandler;

// org.springframework.jdbc.datasource.LazyConnectionDataSourceProxy
// Bağlantı yerine onun proxy'sini verir, gerçek bağlantı ilk kullanımda açılır.
//
// Proxy sınıfı elle yazılmaz, JDK çalışma zamanında üretir (dynamic proxy):
// Connection'ın bütün metotları tek bir InvocationHandler'a gelir.
public class LazyConnectionDataSourceProxy implements DataSource {

    private final DataSource targetDataSource;

    public LazyConnectionDataSourceProxy(DataSource targetDataSource) {
        this.targetDataSource = targetDataSource;
    }

    @Override
    public Connection getConnection() {
        return (Connection) Proxy.newProxyInstance(
                Connection.class.getClassLoader(),
                new Class<?>[] { Connection.class },
                new LazyConnectionInvocationHandler(targetDataSource::getConnection));
    }
}

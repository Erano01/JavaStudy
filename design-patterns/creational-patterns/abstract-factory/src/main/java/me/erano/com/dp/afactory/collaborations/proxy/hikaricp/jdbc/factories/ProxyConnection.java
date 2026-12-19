package me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.factories;

import java.util.function.Consumer;

import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.products.metadata.DatabaseMetaData;
import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.products.statement.PreparedStatement;
import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.products.statement.ProxyPreparedStatement;

// Proxy (factory) -> com.zaxxer.hikari.pool.ProxyConnection
// decorator.p6spy.jdbc'deki ConnectionWrapper ile yapısı aynı, amacı farklıdır:
// Decorator davranış ekler (loglama), Proxy asıl nesneye erişimi ve onun ömrünü yönetir.
public class ProxyConnection implements Connection {

    private final Consumer<Connection> recycler;
    private Connection delegate;

    public ProxyConnection(Connection delegate, Consumer<Connection> recycler) {
        this.delegate = delegate;
        this.recycler = recycler;
    }

    @Override
    public PreparedStatement prepareStatement(String sql) {
        checkOpen();
        return new ProxyPreparedStatement(this, delegate.prepareStatement(sql));
    }

    // Sadeleştirme: HikariCP bunu da sarar.
    @Override
    public DatabaseMetaData getMetaData() {
        checkOpen();
        return delegate.getMetaData();
    }

    // Fiziksel bağlantı kapanmaz, havuza iade edilir.
    // delegate bırakılır: bağlantı artık başkasında olabilir, bu proxy ona bir daha erişememelidir.
    @Override
    public void close() {
        if (delegate != null) {
            Connection physical = delegate;
            delegate = null;
            recycler.accept(physical);
        }
    }

    public void checkOpen() {
        if (delegate == null) {
            throw new IllegalStateException("Connection is closed");
        }
    }
}

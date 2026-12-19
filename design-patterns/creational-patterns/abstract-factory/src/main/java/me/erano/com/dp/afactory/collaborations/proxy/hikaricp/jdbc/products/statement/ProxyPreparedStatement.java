package me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.products.statement;

import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.factories.ProxyConnection;

// Proxy (product) -> com.zaxxer.hikari.pool.ProxyPreparedStatement
// Product da sarılmalıdır: yoksa client bağlantıyı iade ettikten sonra elindeki statement ile
// artık başkasının kullandığı fiziksel bağlantıda SQL çalıştırabilirdi.
//
// Not: HikariCP bunun için açık statement'ları izler ve bağlantı iade edilirken hepsini kapatır.
public class ProxyPreparedStatement implements PreparedStatement {

    private final ProxyConnection connection;
    private final PreparedStatement delegate;

    public ProxyPreparedStatement(ProxyConnection connection, PreparedStatement delegate) {
        this.connection = connection;
        this.delegate = delegate;
    }

    @Override
    public void setString(int parameterIndex, String value) {
        connection.checkOpen();
        delegate.setString(parameterIndex, value);
    }

    @Override
    public void setInt(int parameterIndex, int value) {
        connection.checkOpen();
        delegate.setInt(parameterIndex, value);
    }

    @Override
    public void setBoolean(int parameterIndex, boolean value) {
        connection.checkOpen();
        delegate.setBoolean(parameterIndex, value);
    }

    @Override
    public int executeUpdate() {
        connection.checkOpen();
        return delegate.executeUpdate();
    }
}

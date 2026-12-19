package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.factories;

import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.metadata.DatabaseMetaData;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement.PreparedStatement;
import me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement.PreparedStatementWrapper;

// Decorator (factory) -> com.p6spy.engine.wrapper.ConnectionWrapper
// Hem bir Connection'dır hem de başka bir Connection'ı sarar, client farkı görmez.
// Tek sınıf bütün ailelerle çalışır: LoggingPgConnection, LoggingMySqlConnection yazmak gerekmez.
public class ConnectionWrapper implements Connection {

    private final Connection delegate;

    public ConnectionWrapper(Connection delegate) {
        this.delegate = delegate;
    }

    // SQL'i Connection değil statement çalıştırır. Bu yüzden factory'yi sarmak yetmez,
    // ürettiği product da sarılmalıdır.
    @Override
    public PreparedStatement prepareStatement(String sql) {
        return new PreparedStatementWrapper(delegate.prepareStatement(sql), sql);
    }

    // Loglanacak bir şey yok, product sarılmadan geçer.
    @Override
    public DatabaseMetaData getMetaData() {
        return delegate.getMetaData();
    }

    @Override
    public void close() {
        delegate.close();
    }
}

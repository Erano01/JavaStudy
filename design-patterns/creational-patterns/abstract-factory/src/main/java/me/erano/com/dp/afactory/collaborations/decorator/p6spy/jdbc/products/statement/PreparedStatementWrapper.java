package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement;

import java.util.Map;
import java.util.TreeMap;

// Decorator (product) -> com.p6spy.engine.wrapper.PreparedStatementWrapper
// Her çağrıyı asıl statement'a iletir, çalıştırılan SQL'i ve süresini loglar.
public class PreparedStatementWrapper implements PreparedStatement {

    private final PreparedStatement delegate;
    private final String sql;
    private final Map<Integer, Object> values = new TreeMap<>();

    public PreparedStatementWrapper(PreparedStatement delegate, String sql) {
        this.delegate = delegate;
        this.sql = sql;
    }

    @Override
    public void setString(int parameterIndex, String value) {
        values.put(parameterIndex, value);
        delegate.setString(parameterIndex, value);
    }

    @Override
    public void setInt(int parameterIndex, int value) {
        values.put(parameterIndex, value);
        delegate.setInt(parameterIndex, value);
    }

    @Override
    public void setBoolean(int parameterIndex, boolean value) {
        values.put(parameterIndex, value);
        delegate.setBoolean(parameterIndex, value);
    }

    // Hata fırlatılsa bile loglanır, en çok o zaman işe yarar.
    @Override
    public int executeUpdate() {
        long start = System.nanoTime();
        try {
            return delegate.executeUpdate();
        } finally {
            long elapsedMillis = (System.nanoTime() - start) / 1_000_000;
            System.out.println("[p6spy] " + elapsedMillis + " ms | " + sqlWithValues());
        }
    }

    // Sadece okunabilir log içindir, veritabanına bu metin gönderilmez.
    // Basitleştirme: string literal içindeki '?' karakterleri dikkate alınmıyor.
    private String sqlWithValues() {
        StringBuilder text = new StringBuilder();
        int index = 0;
        for (char c : sql.toCharArray()) {
            if (c == '?') {
                text.append(format(values.get(++index)));
            } else {
                text.append(c);
            }
        }
        return text.toString();
    }

    private static String format(Object value) {
        return value instanceof String ? "'" + ((String) value).replace("'", "''") + "'" : String.valueOf(value);
    }
}

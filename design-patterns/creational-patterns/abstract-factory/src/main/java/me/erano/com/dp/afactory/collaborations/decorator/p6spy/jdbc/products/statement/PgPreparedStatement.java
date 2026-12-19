package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement;

import java.util.Map;
import java.util.TreeMap;

// ConcreteProduct -> org.postgresql.jdbc.PgPreparedStatement
// PostgreSQL extended query protokolü '?' bilmez, pozisyonel $1, $2 ... bekler.
// pgjdbc SQL'i parse edip '?' -> $n dönüşümünü yapar, değerleri SQL'den ayrı olarak
// tipleriyle birlikte (Bind mesajı) gönderir.
public class PgPreparedStatement implements PreparedStatement {

    private final String sql;
    private final Map<Integer, Object> values = new TreeMap<>();
    private final Map<Integer, String> types = new TreeMap<>();

    public PgPreparedStatement(String sql) {
        this.sql = sql;
    }

    @Override
    public void setString(int parameterIndex, String value) {
        bind(parameterIndex, value, "varchar");
    }

    @Override
    public void setInt(int parameterIndex, int value) {
        bind(parameterIndex, value, "int4");
    }

    @Override
    public void setBoolean(int parameterIndex, boolean value) {
        bind(parameterIndex, value, "bool");
    }

    private void bind(int parameterIndex, Object value, String type) {
        values.put(parameterIndex, value);
        types.put(parameterIndex, type);
    }

    @Override
    public int executeUpdate() {
        // Basitleştirme: string literal içindeki '?' karakterleri dikkate alınmıyor.
        StringBuilder nativeSql = new StringBuilder();
        int index = 0;
        for (char c : sql.toCharArray()) {
            if (c == '?') {
                nativeSql.append('$').append(++index);
            } else {
                nativeSql.append(c);
            }
        }

        System.out.println("[pgjdbc] Parse: " + nativeSql);
        for (Map.Entry<Integer, Object> entry : values.entrySet()) {
            System.out.println("[pgjdbc] Bind:  $" + entry.getKey() + " = " + entry.getValue() + " (" + types.get(entry.getKey()) + ")");
        }
        return 1; // simülasyon: etkilenen satır sayısı
    }
}

package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement;

import java.util.Map;
import java.util.TreeMap;

// ConcreteProduct -> com.mysql.cj.jdbc.ClientPreparedStatement
// Connector/J varsayılan olarak (useServerPrepStmts=false) client-side prepared statement kullanır:
// değerleri escape edip '?' yerlerine koyar ve tek bir SQL metni olarak gönderir.
// boolean değerler 1 / 0 olarak yazılır.
public class MySqlPreparedStatement implements PreparedStatement {

    private final String sql;
    private final Map<Integer, String> literals = new TreeMap<>();

    public MySqlPreparedStatement(String sql) {
        this.sql = sql;
    }

    @Override
    public void setString(int parameterIndex, String value) {
        literals.put(parameterIndex, "'" + value.replace("\\", "\\\\").replace("'", "\\'") + "'");
    }

    @Override
    public void setInt(int parameterIndex, int value) {
        literals.put(parameterIndex, String.valueOf(value));
    }

    @Override
    public void setBoolean(int parameterIndex, boolean value) {
        literals.put(parameterIndex, value ? "1" : "0");
    }

    @Override
    public int executeUpdate() {
        // Basitleştirme: string literal içindeki '?' karakterleri dikkate alınmıyor.
        StringBuilder finalSql = new StringBuilder();
        int index = 0;
        for (char c : sql.toCharArray()) {
            if (c == '?') {
                finalSql.append(literals.get(++index));
            } else {
                finalSql.append(c);
            }
        }

        System.out.println("[Connector/J] Query: " + finalSql);
        return 1; // simülasyon: etkilenen satır sayısı
    }
}

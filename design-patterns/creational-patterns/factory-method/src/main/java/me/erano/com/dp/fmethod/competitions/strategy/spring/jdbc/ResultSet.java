package me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc;

import java.util.List;
import java.util.Map;

// java.sql.ResultSet'in sadeleştirilmiş hali
public class ResultSet {

    private final List<Map<String, Object>> rows;
    private int index = -1;

    public ResultSet(List<Map<String, Object>> rows) {
        this.rows = rows;
    }

    public boolean next() {
        return ++index < rows.size();
    }

    public String getString(String column) {
        return (String) rows.get(index).get(column);
    }

    public int getInt(String column) {
        return (Integer) rows.get(index).get(column);
    }
}

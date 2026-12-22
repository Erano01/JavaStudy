package me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc;

import java.util.ArrayList;
import java.util.List;

// Context -> org.springframework.jdbc.core.JdbcTemplate
// Satırları gezmek burada, satırdan nesne yaratmak verilen strategy'de.
// Tek JdbcTemplate nesnesi her product tipi için kullanılır, alt sınıf gerekmez.
public class JdbcTemplate {

    private final DataSource dataSource;

    public JdbcTemplate(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public <T> List<T> query(String sql, RowMapper<T> rowMapper) {
        ResultSet rs = dataSource.executeQuery(sql);
        List<T> results = new ArrayList<>();
        int rowNum = 0;
        while (rs.next()) {
            results.add(rowMapper.mapRow(rs, rowNum++));
        }
        return results;
    }
}

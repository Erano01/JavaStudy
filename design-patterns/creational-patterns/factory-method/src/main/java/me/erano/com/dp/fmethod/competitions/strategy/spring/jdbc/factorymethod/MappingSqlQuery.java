package me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.factorymethod;

import java.util.List;

import me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.DataSource;
import me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.JdbcTemplate;
import me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.ResultSet;

// Karşılaştırma için: aynı işin Factory Method hali, Spring'de ikisi de vardır.
// Creator -> org.springframework.jdbc.object.MappingSqlQuery
// Her product tipi (hatta her sorgu) için alt sınıf gerekir. Karşılığında sorgu, SQL'i ile birlikte
// adı olan, tekrar kullanılabilen bir nesne olur. Pratikte JdbcTemplate + RowMapper çok daha yaygındır.
public abstract class MappingSqlQuery<T> {

    private final JdbcTemplate jdbcTemplate;
    private final String sql;

    protected MappingSqlQuery(DataSource dataSource, String sql) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.sql = sql;
    }

    // Gerçekte de içeride RowMapper'a çevrilir (MappingSqlQueryWithParameters.RowMapperImpl)
    public List<T> execute() {
        return jdbcTemplate.query(sql, this::mapRow);
    }

    // factory method
    protected abstract T mapRow(ResultSet rs, int rowNum);
}

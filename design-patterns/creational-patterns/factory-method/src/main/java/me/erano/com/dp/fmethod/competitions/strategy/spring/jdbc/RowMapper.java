package me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc;

// Strategy -> org.springframework.jdbc.core.RowMapper
// Supplier'dan farkı: product'ı parametreden (satırdan) üretir.
@FunctionalInterface
public interface RowMapper<T> {

    T mapRow(ResultSet rs, int rowNum);
}

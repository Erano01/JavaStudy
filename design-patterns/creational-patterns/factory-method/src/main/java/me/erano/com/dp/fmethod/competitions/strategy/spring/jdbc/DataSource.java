package me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc;

// Sadeleştirme: javax.sql.DataSource + Connection + Statement tek interface'te
@FunctionalInterface
public interface DataSource {

    ResultSet executeQuery(String sql);
}

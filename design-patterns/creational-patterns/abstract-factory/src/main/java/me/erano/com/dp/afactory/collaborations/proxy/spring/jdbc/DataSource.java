package me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc.factories.Connection;

// javax.sql.DataSource -> Connection'ın nereden geldiğini client'tan gizler.
public interface DataSource {

    Connection getConnection();
}

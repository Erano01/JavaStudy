package me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc;

import me.erano.com.dp.afactory.collaborations.proxy.hikaricp.jdbc.factories.Connection;

// javax.sql.DataSource -> Connection'ın nereden geldiğini client'tan gizler.
public interface DataSource {

    Connection getConnection();
}

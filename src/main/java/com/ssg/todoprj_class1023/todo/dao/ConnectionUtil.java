package com.ssg.todoprj_class1023.todo.dao;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public enum ConnectionUtil {
    INSTANCE; // Singleton pattern
    private HikariDataSource ds;

    // ConnectionUtil 은 서버를 띄우자마자 객체를 생성하겠다.
    ConnectionUtil() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/sqldb?serverTimezone=Asia/Seoul&characterEncoding=UTF-8");
        config.setUsername("root");
        config.setPassword("mysql1234");
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        ds = new HikariDataSource(config);
    }

    // ConnectionUtil.INSTANCE.getConnection() 으로 Connection 얻을 수 있도록 구성함
    public Connection getConnection() throws Exception {
        return ds.getConnection();
    }


}

package ua.example.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private final DBConfig cfg;

    public DBConnection(DBConfig cfg) {
        this.cfg = cfg;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(cfg.getUrl(), cfg.getUser(), cfg.getPassword());
    }
}

package ua.example.db;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DBConfig {
    private final Properties props = new Properties();

    public DBConfig() {
        try (InputStream is = DBConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) throw new RuntimeException("config.properties not found in resources");
            props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public String getUrl() {
        return props.getProperty("db.url");
    }

    public String getUser() {
        return props.getProperty("db.user");
    }

    public String getPassword() {
        return props.getProperty("db.password");
    }
}

package com.carwash;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Database {
    private static HikariDataSource ds;

    static {
        Properties p = new Properties();
        // 1) check external file at working directory
        File external = new File("./config.properties");
        try {
            if (external.exists()) {
                try (InputStream in = new FileInputStream(external)) {
                    p.load(in);
                }
            } else {
                // 2) try classpath config.properties
                try (InputStream in = Database.class.getClassLoader().getResourceAsStream("config.properties")) {
                    if (in != null) p.load(in);
                    else {
                        // 3) fallback to example
                        try (InputStream ex = Database.class.getClassLoader().getResourceAsStream("config.example.properties")) {
                            if (ex != null) p.load(ex);
                        }
                    }
                }
            }

            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(p.getProperty("db.url", "jdbc:mysql://localhost:3306/carwash?useSSL=false&serverTimezone=UTC"));
            config.setUsername(p.getProperty("db.user", "carwash_user"));
            config.setPassword(p.getProperty("db.password", "carwash_pass"));
            config.setMaximumPoolSize(Integer.parseInt(p.getProperty("db.maximumPoolSize", "10")));

            ds = new HikariDataSource(config);
        } catch (IOException e) {
            throw new ExceptionInInitializerError("Failed to load DB config: " + e.getMessage());
        }
    }

    public static DataSource getDataSource() {
        return ds;
    }

    public static void close() {
        if (ds != null) ds.close();
    }
}

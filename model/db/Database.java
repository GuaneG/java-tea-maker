package model.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    // Bağlantı bilgileri ortam değişkenlerinden okunur; ayarlanmamışsa
    // yerel geliştirme için makul varsayılanlar kullanılır.
    // Gizli bilgileri (şifre) koda gömmeyin -> DB_PASSWORD ile verin.
    private static final String URL =
            envOrDefault("DB_URL", "jdbc:mysql://localhost:3306/se3317");
    private static final String USER =
            envOrDefault("DB_USER", "root");
    private static final String PASSWORD =
            envOrDefault("DB_PASSWORD", "");

    private static String envOrDefault(String key, String def) {
        String value = System.getenv(key);
        return (value == null || value.isEmpty()) ? def : value;
    }

    public Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("JDBC connection failed", e);
        }
    }
}

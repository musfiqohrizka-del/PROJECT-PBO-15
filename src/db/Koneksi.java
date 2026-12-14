package db;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;


public class Koneksi {
    private static final Properties cfg = new Properties();

    static {

        cfg.setProperty("host", "localhost");
        cfg.setProperty("port", "3306");
        cfg.setProperty("database", "db_pilah_sampah");
        cfg.setProperty("user", "root");
        cfg.setProperty("password", "");
        
        try (FileInputStream in = new FileInputStream("config.properties")) {
            cfg.load(in);
        } catch (Exception e) {

        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Connector/J belum ditambahkan ke project (folder lib).", e);
        }
        String url = "jdbc:mysql://" + cfg.getProperty("host") + ":" + cfg.getProperty("port") + "/"
            + cfg.getProperty("database")
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Makassar";
        return DriverManager.getConnection(url, cfg.getProperty("user"), cfg.getProperty("password"));
    }

    public static boolean tes() {
        try (Connection c = getConnection()) {
            return c != null && !c.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
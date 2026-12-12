package util;

import java.net.URI;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/tn_exam_checker?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "Root@16102004";

    static {
        try {
            // Explicitly load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Obtains a new database connection using cloud environment variables when present,
     * falling back to local MySQL settings for development.
     *
     * Supported environment variables:
     * - DB_URL, DB_USER, DB_PASSWORD (supports jdbc:mysql:// or mysql:// URIs)
     * - MYSQL_URL (Railway/cloud URI format mysql://user:pass@host:port/db)
     * - MYSQLHOST, MYSQLPORT, MYSQLDATABASE, MYSQLUSER, MYSQLPASSWORD (Railway MySQL vars)
     *
     * @return Connection object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        String envUrl = firstNonBlank(System.getenv("DB_URL"), System.getenv("MYSQL_URL"));
        String envUser = firstNonBlank(System.getenv("DB_USER"), System.getenv("MYSQLUSER"));
        String envPassword = firstNonBlank(System.getenv("DB_PASSWORD"), System.getenv("MYSQLPASSWORD"));

        if (envUrl != null) {
            if (envUrl.startsWith("jdbc:")) {
                String user = envUser != null ? envUser : DEFAULT_USER;
                String password = envPassword != null ? envPassword : DEFAULT_PASSWORD;
                return DriverManager.getConnection(envUrl, user, password);
            }
            if (envUrl.startsWith("mysql://")) {
                return connectFromMysqlUri(envUrl, envUser, envPassword);
            }
        }

        String mysqlHost = firstNonBlank(System.getenv("MYSQLHOST"), System.getenv("DB_HOST"));
        if (mysqlHost != null) {
            String port = firstNonBlank(System.getenv("MYSQLPORT"), System.getenv("DB_PORT"), "3306");
            String dbName = firstNonBlank(System.getenv("MYSQLDATABASE"), System.getenv("DB_NAME"), "tn_exam_checker");
            String user = envUser != null ? envUser : DEFAULT_USER;
            String password = envPassword != null ? envPassword : DEFAULT_PASSWORD;
            String jdbcUrl = "jdbc:mysql://" + mysqlHost + ":" + port + "/" + dbName
                    + "?allowPublicKeyRetrieval=true&serverTimezone=UTC";
            return DriverManager.getConnection(jdbcUrl, user, password);
        }

        return DriverManager.getConnection(DEFAULT_URL, DEFAULT_USER, DEFAULT_PASSWORD);
    }

    private static Connection connectFromMysqlUri(String rawUri, String fallbackUser, String fallbackPassword) throws SQLException {
        try {
            URI uri = URI.create(rawUri);
            String user = fallbackUser;
            String password = fallbackPassword;
            if (uri.getUserInfo() != null && !uri.getUserInfo().isEmpty()) {
                String[] parts = uri.getUserInfo().split(":", 2);
                if (parts.length >= 1 && !parts[0].isEmpty()) {
                    user = parts[0];
                }
                if (parts.length == 2) {
                    password = parts[1];
                }
            }
            int port = uri.getPort() > 0 ? uri.getPort() : 3306;
            String path = uri.getPath() != null && uri.getPath().length() > 1 ? uri.getPath().substring(1) : "tn_exam_checker";
            String query = uri.getQuery();
            String params = (query != null && !query.isEmpty())
                    ? query
                    : "allowPublicKeyRetrieval=true&serverTimezone=UTC";
            String jdbcUrl = "jdbc:mysql://" + uri.getHost() + ":" + port + "/" + path + "?" + params;
            return DriverManager.getConnection(jdbcUrl, user, password);
        } catch (IllegalArgumentException e) {
            throw new SQLException("Invalid MySQL connection URI in environment variables: " + e.getMessage(), e);
        }
    }

    private static String firstNonBlank(String... values) {
        for (String val : values) {
            if (val != null && !val.trim().isEmpty()) {
                return val.trim();
            }
        }
        return null;
    }
}

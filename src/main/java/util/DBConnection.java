package util;

import java.net.URI;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Obtains a new database connection strictly from environment variables.
     *
     * Supported environment variables:
     * - DB_URL, DB_USER, DB_PASSWORD (supports jdbc:mysql:// or mysql:// URIs)
     * - MYSQL_URL (URI format mysql://user:pass@host:port/db)
     * - DB_HOST / MYSQLHOST, DB_PORT / MYSQLPORT, DB_NAME / MYSQLDATABASE,
     *   DB_USER / MYSQLUSER, DB_PASSWORD / MYSQLPASSWORD
     *
     * @return Connection object
     * @throws SQLException if configuration is missing or connection fails
     */
    public static Connection getConnection() throws SQLException {
        String envUrl = firstNonBlank(System.getenv("DB_URL"), System.getenv("MYSQL_URL"));
        String envUser = firstNonBlank(System.getenv("DB_USER"), System.getenv("MYSQLUSER"));
        String envPassword = firstNonBlank(System.getenv("DB_PASSWORD"), System.getenv("MYSQLPASSWORD"));

        if (envUrl != null) {
            if (envUrl.startsWith("jdbc:")) {
                if (envUser == null) {
                    throw new SQLException("DB_USER (or MYSQLUSER) must be set when using a JDBC DB_URL.");
                }
                return DriverManager.getConnection(envUrl, envUser, envPassword != null ? envPassword : "");
            }
            if (envUrl.startsWith("mysql://")) {
                return connectFromMysqlUri(envUrl, envUser, envPassword);
            }
            throw new SQLException("Unsupported DB_URL format. Expected jdbc:mysql:// or mysql:// URI.");
        }

        String host = firstNonBlank(System.getenv("DB_HOST"), System.getenv("MYSQLHOST"));
        String dbName = firstNonBlank(System.getenv("DB_NAME"), System.getenv("MYSQLDATABASE"));
        if (host != null && dbName != null && envUser != null) {
            String port = firstNonBlank(System.getenv("DB_PORT"), System.getenv("MYSQLPORT"), "3306");
            String jdbcUrl = "jdbc:mysql://" + host + ":" + port + "/" + dbName
                    + "?allowPublicKeyRetrieval=true&serverTimezone=UTC";
            return DriverManager.getConnection(jdbcUrl, envUser, envPassword != null ? envPassword : "");
        }

        throw new SQLException(
                "Database environment variables not configured. " +
                "Set DB_URL, DB_USER, and DB_PASSWORD (or MYSQL_URL / MYSQLHOST, MYSQLDATABASE, MYSQLUSER, MYSQLPASSWORD)."
        );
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
            if (user == null || uri.getHost() == null || uri.getPath() == null || uri.getPath().length() <= 1) {
                throw new SQLException("Incomplete MySQL connection URI: host, database name, and user are required.");
            }
            int port = uri.getPort() > 0 ? uri.getPort() : 3306;
            String dbName = uri.getPath().substring(1);
            String query = uri.getQuery();
            String params = (query != null && !query.isEmpty())
                    ? query
                    : "allowPublicKeyRetrieval=true&serverTimezone=UTC";
            String jdbcUrl = "jdbc:mysql://" + uri.getHost() + ":" + port + "/" + dbName + "?" + params;
            return DriverManager.getConnection(jdbcUrl, user, password != null ? password : "");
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

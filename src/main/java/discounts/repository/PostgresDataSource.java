package discounts.repository;

import discounts.config.AppProperties;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Источник соединений с PostgreSQL.
 * Параметры подключения загружаются из {@link AppProperties}.
 *
 * @author Кричфалуши С.В.
 */
public final class PostgresDataSource {

    private PostgresDataSource() { }

    static {
        try {
            Class.forName(AppProperties.get("db.driver.class"));
        } catch (ClassNotFoundException ex) {
            throw new ExceptionInInitializerError("JDBC driver not found: " + ex);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            AppProperties.get("db.url"),
            AppProperties.get("db.login"),
            AppProperties.get("db.password")
        );
    }
}

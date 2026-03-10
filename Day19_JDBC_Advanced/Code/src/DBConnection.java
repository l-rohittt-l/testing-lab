/**
 * Day 19 - Database Connection Utility
 * Centralises JDBC connection creation using a config pattern
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Update these values for your local database
    private static final String URL      = "jdbc:mysql://localhost:3306/wipro_training";
    private static final String USER     = "root";
    private static final String PASSWORD = "password";

    // Return a new connection (caller is responsible for closing it)
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

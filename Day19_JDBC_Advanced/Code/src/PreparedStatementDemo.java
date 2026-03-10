/**
 * Day 19 - PreparedStatement for parameterised queries
 * Prevents SQL injection and improves performance with repeated queries
 */
import java.sql.*;

public class PreparedStatementDemo {

    public static void main(String[] args) {

        // ── Create table and insert via PreparedStatement ─────
        String createTable = "CREATE TABLE IF NOT EXISTS employees (" +
                             "id INT PRIMARY KEY AUTO_INCREMENT, " +
                             "name VARCHAR(100), " +
                             "department VARCHAR(50), " +
                             "salary DOUBLE)";

        String insertSQL   = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";
        String selectSQL   = "SELECT * FROM employees WHERE department = ?";
        String updateSQL   = "UPDATE employees SET salary = ? WHERE name = ?";
        String deleteSQL   = "DELETE FROM employees WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            // Create table
            conn.createStatement().executeUpdate(createTable);
            System.out.println("Table ready.");

            // ── Batch INSERT ──────────────────────────────────
            try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                Object[][] data = {
                    {"Alice",  "Engineering", 85000.0},
                    {"Bob",    "QA",          70000.0},
                    {"Carol",  "Engineering", 92000.0},
                    {"David",  "HR",          60000.0},
                };
                for (Object[] row : data) {
                    ps.setString(1, (String) row[0]);
                    ps.setString(2, (String) row[1]);
                    ps.setDouble(3, (Double) row[2]);
                    ps.addBatch();
                }
                int[] counts = ps.executeBatch();
                System.out.println("Batch inserted: " + counts.length + " rows");
            }

            // ── Parameterised SELECT ──────────────────────────
            try (PreparedStatement ps = conn.prepareStatement(selectSQL)) {
                ps.setString(1, "Engineering");
                ResultSet rs = ps.executeQuery();
                System.out.println("
Engineering employees:");
                while (rs.next()) {
                    System.out.printf("  id=%-3d name=%-10s salary=%.2f%n",
                        rs.getInt("id"), rs.getString("name"), rs.getDouble("salary"));
                }
            }

            // ── UPDATE ────────────────────────────────────────
            try (PreparedStatement ps = conn.prepareStatement(updateSQL)) {
                ps.setDouble(1, 95000.0);
                ps.setString(2, "Alice");
                int rows = ps.executeUpdate();
                System.out.println("
Updated rows: " + rows);
            }

            // ── Transaction Management ────────────────────────
            System.out.println("
=== Transaction Demo ===");
            conn.setAutoCommit(false);  // start transaction
            try (PreparedStatement ps = conn.prepareStatement(updateSQL)) {
                ps.setDouble(1, 75000.0);
                ps.setString(2, "Bob");
                ps.executeUpdate();
                // Simulate a problem (uncomment to test rollback):
                // if (true) throw new SQLException("Simulated error");
                conn.commit();
                System.out.println("Transaction committed.");
            } catch (SQLException e) {
                conn.rollback();
                System.out.println("Transaction rolled back: " + e.getMessage());
            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("DB Error: " + e.getMessage());
            System.out.println("(Run with a real MySQL instance to test fully)");
        }
    }
}

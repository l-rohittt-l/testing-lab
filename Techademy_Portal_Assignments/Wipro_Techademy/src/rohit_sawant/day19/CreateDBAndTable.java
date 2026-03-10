package rohit_sawant.day19;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateDBAndTable {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/";
        String username = "root";
        String password = "root";

        Connection con = null;
        Statement stmt = null;

        try {

            System.out.println("Step 1: Loading MySQL Driver into Java Program");
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("Step 2: Establishing connection with MySQL Server (without selecting any database)");
            con = DriverManager.getConnection(url, username, password);
            stmt = con.createStatement();

            System.out.println("Step 3: Creating a new database named company_db if it does not already exist");
            String createDB = "CREATE DATABASE IF NOT EXISTS company_db";
            stmt.executeUpdate(createDB);

            System.out.println("Step 4: Closing first connection to MySQL Server");
            con.close();

            System.out.println("Step 5: Connecting again, but this time selecting the database company_db");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company_db", username, password);
            stmt = con.createStatement();

            System.out.println("Step 6: Creating table employee_details inside company_db database");
            String createTable = "CREATE TABLE IF NOT EXISTS employee_details ("
                    + "emp_id INT PRIMARY KEY, "
                    + "emp_name VARCHAR(50), "
                    + "emp_dept VARCHAR(30), "
                    + "emp_salary DECIMAL(10,2)"
                    + ")";

            stmt.executeUpdate(createTable);

            System.out.println("Step 7: Database and table creation completed successfully");

            con.close();

        } catch (Exception e) {
            System.out.println("Error occurred: " + e);
        }
    }
}

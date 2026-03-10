package rohit_sawant.day19;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertData {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "root";

        Connection con = null;
        PreparedStatement ps = null;

        try {

            System.out.println("Step 1: Loading MySQL Driver into Java Program");
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("Step 2: Establishing connection with database company_db");
            con = DriverManager.getConnection(url, username, password);

            System.out.println("Step 3: Preparing SQL query for inserting data safely");
            String insertQuery = "INSERT INTO employee_details (emp_id, emp_name, emp_dept, emp_salary) VALUES (?, ?, ?, ?)";

            ps = con.prepareStatement(insertQuery);

            System.out.println("Step 4: Setting values for first employee record");
            ps.setInt(1, 101);
            ps.setString(2, "Rohit Sharma");
            ps.setString(3, "IT");
            ps.setDouble(4, 55000.00);

            System.out.println("Step 5: Executing insert operation in database");
            int rows = ps.executeUpdate();

            System.out.println("Step 6: Checking whether insertion was successful");
            if (rows > 0) {
                System.out.println("Data inserted successfully into employee_details table");
            } else {
                System.out.println("Data insertion failed");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error occurred: " + e);
        }
    }
}

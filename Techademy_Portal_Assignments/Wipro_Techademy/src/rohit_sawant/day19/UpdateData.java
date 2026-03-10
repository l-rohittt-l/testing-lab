package rohit_sawant.day19;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateData {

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

            System.out.println("Step 3: Preparing SQL query to update multiple columns of an employee");
            String updateQuery = 
                "UPDATE employee_details SET emp_name = ?, emp_dept = ?, emp_salary = ? WHERE emp_id = ?";

            ps = con.prepareStatement(updateQuery);

            System.out.println("Step 4: Setting new values for the employee record");

            ps.setString(1, "Rohit Kumar");      // New Name
            ps.setString(2, "Data Science");     // New Department
            ps.setDouble(3, 72000.00);           // New Salary
            ps.setInt(4, 101);                   // Which employee to update

            System.out.println("Step 5: Executing update operation in database");
            int rows = ps.executeUpdate();

            System.out.println("Step 6: Checking whether update was successful");
            if (rows > 0) {
                System.out.println("Employee record updated successfully");
            } else {
                System.out.println("No record found with given employee ID");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error occurred: " + e);
        }
    }
}

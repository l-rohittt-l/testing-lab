package rohit_sawant.day19;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Scanner;

public class CallEmployeeById {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "root";

        Connection con = null;
        CallableStatement cs = null;

        try {

            Scanner sc = new Scanner(System.in);

            System.out.println("Step 1: Loading MySQL Driver into Java Program");
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("Step 2: Establishing connection with company_db database");
            con = DriverManager.getConnection(url, username, password);

            System.out.println("Step 3: Preparing to call stored procedure getEmployeeById");
            String callProcedure = "{CALL getEmployeeById(?)}";
            cs = con.prepareCall(callProcedure);

            System.out.println("Step 4: Taking Employee ID as input from user");
            System.out.print("Enter Employee ID: ");
            int empId = sc.nextInt();

            System.out.println("Step 5: Setting employee ID as input parameter");
            cs.setInt(1, empId);

            System.out.println("Step 6: Executing stored procedure in MySQL");
            ResultSet rs = cs.executeQuery();

            String line = "-------------------------------------------------------------";

            System.out.println(line);
            System.out.printf(
                    "| %-5s | %-20s | %-12s | %-10s |\n",
                    "ID", "Name", "Department", "Salary");
            System.out.println(line);

            System.out.println("Step 7: Reading data returned by stored procedure");

            if (rs.next()) {
                System.out.printf(
                        "| %-5d | %-20s | %-12s | %-10.2f |\n",
                        rs.getInt("emp_id"),
                        rs.getString("emp_name"),
                        rs.getString("emp_dept"),
                        rs.getDouble("emp_salary"));
            } else {
                System.out.println("No employee found with given ID");
            }

            System.out.println(line);
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error occurred: " + e);
        }
    }
}

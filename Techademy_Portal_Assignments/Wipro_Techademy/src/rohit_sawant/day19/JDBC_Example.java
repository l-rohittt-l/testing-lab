package rohit_sawant.day19;

import java.sql.*;

public class JDBC_Example {

    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee_db", "root", "root");

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("select * from employee");

            String line = "----------------------------------------------------------------------------------------------------------------------";

            System.out.println(line);
            System.out.printf(
                    "| %-5s | %-20s | %-8s | %-5s | %-25s | %-12s | %-10s | %-8s |\n",
                    "ID", "Name", "Gender", "Age", "Address", "Mobile", "Dept", "Salary");
            System.out.println(line);

            while (rs.next()) {

                String fullName = rs.getString("First_Name") + " " + rs.getString("Last_Name");

                System.out.printf(
                        "| %-5d | %-20s | %-8s | %-5d | %-25s | %-12d | %-10s | %-8s |\n",
                        rs.getInt("Employee_ID"),
                        fullName,
                        rs.getString("Gender"),
                        rs.getInt("Age"),
                        rs.getString("Address"),
                        rs.getLong("Mobile_Number"),
                        rs.getString("Dept"),
                        rs.getString("Salary"));
            }

            System.out.println(line);
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

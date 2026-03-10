package TestNG;

import java.sql.*;

public class DBUtils {

    public static Object[][] getDBData(String query) throws Exception {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "root"; // ← change this

        Connection con = DriverManager.getConnection(url, user, pass);

        Statement stmt = con.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);

        ResultSet rs = stmt.executeQuery(query);

        ResultSetMetaData meta = rs.getMetaData();
        int colCount = meta.getColumnCount();

        rs.last();
        int rowCount = rs.getRow();
        rs.beforeFirst();

        Object[][] data = new Object[rowCount][colCount];

        int i = 0;
        while (rs.next()) {
            for (int j = 0; j < colCount; j++) {
                data[i][j] = rs.getObject(j + 1);
            }
            i++;
        }

        rs.close();
        stmt.close();
        con.close();

        return data;
    }
}

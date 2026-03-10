package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DBUtil {


    public static Object[][] getDBData() {

        List<Object[]> dataList =
        new ArrayList<>();


        try {

            Connection conn =
            DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/loginDB",
            "root",
            "root");   // use your password


            Statement stmt =
            conn.createStatement();


            ResultSet rs =
            stmt.executeQuery(
            "SELECT * FROM login_data");


            while(rs.next()) {

                String username =
                rs.getString("username");

                String password =
                rs.getString("password");

                String expected =
                rs.getString("expected");


                if(username == null)
                    username = "";

                if(password == null)
                    password = "";

                if(expected == null)
                    expected = "";


                dataList.add(new Object[] {

                username,
                password,
                expected

                });

            }


            conn.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }


        Object[][] data =
        new Object[dataList.size()][3];


        for(int i=0;i<dataList.size();i++) {

            data[i] = dataList.get(i);

        }


        return data;

    }

}
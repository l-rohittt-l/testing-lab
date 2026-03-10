package tests;

import org.testng.annotations.Test;
import utils.DBUtil;

public class DBTest {

@Test
public void testDB() {

Object[][] data =
DBUtil.getDBData();


for(int i=0;i<data.length;i++) {

System.out.println(

data[i][0] + " "
+ data[i][1] + " "
+ data[i][2]

);

}

}

}
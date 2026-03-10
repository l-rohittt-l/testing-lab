//package utils;
//
//import org.testng.annotations.DataProvider;
//
//public class DataProviderClass {
//
//
//    // ========================================
//    // Requirement Line:
//    // Create DataProvider that supplies
//    // multiple sets of login credentials
//    // ========================================
//    
//    @DataProvider(name="loginData")
//    public Object[][] getLoginData() {
//        
//        
//        return new Object[][] {
//            
//        // username , password , expectedResult
//        
//        // Valid username & valid password → Login success
//        {"tomsmith","SuperSecretPassword!","success"},
//        
//        
//        // Valid username & invalid password → Error message
//        {"tomsmith","wrongpass","failure"},
//        
//        
//        // Invalid username & valid password → Error message
//        {"wronguser","SuperSecretPassword!","failure"},
//        
//        
//        // Empty fields → Validation message
//        {"","","empty"}
//        
//        
//        };
//        
//    }
//
//}


//package utils;
//
//import org.testng.annotations.DataProvider;
//
//public class DataProviderClass {
//
//    @DataProvider(name="excelLoginData")
//
//    public Object[][] getExcelData() {
//
//        return ExcelReader.getExcelData();
//
//    }
//
//}


package utils;

import org.testng.annotations.DataProvider;

public class DataProviderClass {


    @DataProvider(name="universalLoginData")
    public Object[][] getData() {


        String source =
        ConfigReader.getProperty("datasource");


        System.out.println("Datasource = " + source);


        if(source.equalsIgnoreCase("excel")) {

            System.out.println("Excel selected");

            return ExcelReader.getExcelData();

        }

        else if(source.equalsIgnoreCase("db")) {

            System.out.println("DB selected");

            return DBUtil.getDBData();

        }

        else {

            throw new RuntimeException(
            "Invalid datasource in config");

        }

    }

}
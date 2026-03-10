package practice.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class LoginTests3 {

    WebDriver driver; // creating driver reference so all methods can use it


    // this runs BEFORE every test execution
    // means before each username-password pair test
    @BeforeMethod
    public void setup() {

        // opening chrome browser
        driver = new ChromeDriver();

        // maximizing window so elements are visible properly
        driver.manage().window().maximize();

        // opening the login page
        driver.get("https://practicetestautomation.com/practice-test-login");
    }



    // this is actual test
    // it will run once for every row in csv file
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

        // entering username from csv file
        driver.findElement(By.id("username")).sendKeys(username);

        // entering password from csv file
        driver.findElement(By.id("password")).sendKeys(password);

        // clicking login button
        driver.findElement(By.id("submit")).click();

        // printing which data is currently used
        System.out.println("Running test with → " + username + " | " + password);
    }



    // this runs AFTER each test
    // closes browser after each login attempt
    @AfterMethod
    public void teardown() {

        if(driver != null) {
        	driver.quit(); // closing browser completely
        }
    }



    // this method supplies test data to test method
    // it reads username and password from csv file
    @DataProvider(name = "loginData")
    public Object[][] getData() {

        // path of your csv file (change if location different)
        String filePath = "C:\\Wipro\\Day\\TestNG2\\TestData\\LoginData - Sheet1.csv";

        // list to store all rows
        List<Object[]> data = new ArrayList<>();

        try {
            // opening file reader
            BufferedReader br = new BufferedReader(new FileReader(filePath));

            String line;

            // skipping first row because it is header (Username,Password)
            br.readLine();

            // reading each line one by one
            while ((line = br.readLine()) != null) {

                // splitting values by comma
                String[] values = line.split(",");

                // adding username and password into list
                data.add(new Object[]{values[0], values[1]});
            }

            // closing reader
            br.close();

        } catch (Exception e) {
            e.printStackTrace(); // print error if file not found etc
        }


        // converting list into 2D array because TestNG needs Object[][]
        Object[][] array = new Object[data.size()][2];

        for (int i = 0; i < data.size(); i++) {
            array[i] = data.get(i);
        }

        return array; // sending data to test method
    }
}

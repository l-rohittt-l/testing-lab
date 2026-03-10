package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class LoginTest {
	// Stop display of SLF4J logs
	static {
        java.util.logging.Logger.getLogger("org.testng").setLevel(java.util.logging.Level.OFF);
        java.util.logging.Logger.getLogger("org.openqa.selenium").setLevel(java.util.logging.Level.SEVERE);
    }

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // change URL to your login page
        driver.get("https://practicetestautomation.com/practice-test-login");
    }

    @Test(dataProvider = "dbData")
    public void loginTest(String username, String password) {

        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("submit")).click();

        System.out.println("Login executed with: " + username);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @DataProvider(name = "dbData")
    public Object[][] getDBData() throws Exception {

        String query = "SELECT username,password FROM login_data";

        return DBUtils.getDBData(query);
    }
}

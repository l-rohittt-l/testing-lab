package rohit_sawant.assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

/*
============================================
Page Object Model + Data-Driven Testing
============================================
*/

// ------------------------------
// Page Object Class
// ------------------------------
class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By usernameField = By.id("username");
    By passwordField = By.id("password");
    By loginButton   = By.cssSelector("button[type='submit']");
    By messageText   = By.id("flash");

    // Login Method
    public void login(String username, String password) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);

        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);

        driver.findElement(loginButton).click();
    }

    // Get Result Message
    public String getMessage() {
        return driver.findElement(messageText).getText();
    }
}


// ------------------------------
// Test Class
// ------------------------------
public class Day24 {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][]{
                {"tomsmith", "SuperSecretPassword!"},  // valid credentials
                {"wrongUser", "wrongPass"}             // invalid credentials
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(String user, String pass) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.get("https://the-internet.herokuapp.com/login");
            driver.manage().window().maximize();

            // Implicit wait to ensure elements are present
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Create Page Object
            LoginPage loginPage = new LoginPage(driver);

            // Perform Login
            loginPage.login(user, pass);

            // Capture Message
            String message = loginPage.getMessage();

            // Validate Result
            if (user.equals("tomsmith") && pass.equals("SuperSecretPassword!")) {
                Assert.assertTrue(message.contains("You logged into a secure area!"));
            } else {
                Assert.assertTrue(message.contains("Your username is invalid!"));
            }

        } finally {
            // Always close browser even if test fails
            driver.quit();
        }
    }
}
	
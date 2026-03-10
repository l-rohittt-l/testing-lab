package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {

    WebDriver driver;

    // BeforeMethod → Open Browser
    @BeforeMethod
    public void openBrowser() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");
    }


    // Test with DataProvider
    @Test(dataProvider = "loginData")
    public void loginTest(String username,
                          String password,
                          boolean expectedResult) {

        driver.findElement(By.id("user-name"))
                .sendKeys(username);

        driver.findElement(By.id("password"))
                .sendKeys(password);

        driver.findElement(By.id("login-button"))
                .click();


        boolean loginSuccess;

        try {

            loginSuccess = driver.findElement(
                    By.className("inventory_list"))
                    .isDisplayed();

        } catch (Exception e) {

            loginSuccess = false;

        }

        Assert.assertEquals(loginSuccess, expectedResult);

    }


    // DataProvider
    @DataProvider(name = "loginData")
    public Object[][] getData() {

        return new Object[][]{

                {"standard_user", "secret_sauce", true},
                {"locked_out_user", "secret_sauce", false},
                {"standard_user", "wrong_pass", false}

        };
    }


    // AfterMethod → Close Browser
    @AfterMethod
    public void closeBrowser() {

        driver.quit();

    }

}
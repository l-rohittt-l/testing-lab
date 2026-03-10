package com.wipro.tests;

import com.wipro.pages.InventoryPage;
import com.wipro.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Day 34 - LoginTest: uses Page Object Model + Page Factory
 * Tests login scenarios on SauceDemo
 */
public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver    = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
        loginPage = new LoginPage(driver);  // PageFactory runs here
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test(description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products",
            "Should land on Products page after valid login.");
        System.out.println("Products found: " + inventoryPage.getProductCount());
    }

    @Test(description = "Verify error message on invalid credentials")
    public void testInvalidLogin() {
        loginPage.enterUsername("invalid_user");
        loginPage.enterPassword("wrong_pass");
        loginPage.clickLoginButton();
        String error = loginPage.getErrorMessage();
        System.out.println("Error message: " + error);
        Assert.assertTrue(error.contains("Username and password do not match"),
            "Error message should mention invalid credentials.");
    }

    @Test(description = "Verify error when username is empty")
    public void testEmptyUsername() {
        loginPage.enterUsername("");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Username is required"));
    }

    @Test(description = "Verify all products visible after login")
    public void testInventoryProducts() {
        InventoryPage inventoryPage = loginPage.login("standard_user", "secret_sauce");
        Assert.assertEquals(inventoryPage.getProductCount(), 6,
            "Inventory should display 6 products.");
        System.out.println("Products: " + inventoryPage.getAllProductNames());
    }
}

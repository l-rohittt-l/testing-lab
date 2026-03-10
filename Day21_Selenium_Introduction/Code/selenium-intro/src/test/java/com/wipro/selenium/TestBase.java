package com.wipro.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Day 21 - TestBase: shared setup and teardown for all tests
 */
public class TestBase {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // WebDriverManager downloads the correct ChromeDriver automatically
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless");  // uncomment to run headless
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        driver.manage().timeouts()
              .implicitlyWait(java.time.Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

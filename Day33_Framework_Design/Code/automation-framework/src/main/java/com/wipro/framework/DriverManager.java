package com.wipro.framework;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * Day 33 - DriverManager: Singleton + Factory pattern
 * Ensures only ONE WebDriver instance per thread (thread-safe with ThreadLocal)
 */
public class DriverManager {

    // ThreadLocal ensures each thread gets its own WebDriver (parallel-safe)
    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    // Private constructor – prevents direct instantiation
    private DriverManager() {}

    public static WebDriver getDriver() {
        return driverThread.get();
    }

    // Factory method: create driver based on browser name
    public static void initDriver(String browser) {
        WebDriver driver;
        switch (browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                driver = new ChromeDriver(options);
                break;
        }
        driver.manage().timeouts()
              .implicitlyWait(java.time.Duration.ofSeconds(10));
        driverThread.set(driver);
    }

    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            driverThread.remove();  // prevent memory leaks
        }
    }
}

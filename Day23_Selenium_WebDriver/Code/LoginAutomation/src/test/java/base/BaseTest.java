package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import org.testng.ITestResult;
import utils.ScreenshotUtil;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.logging.Level;
import java.util.logging.Logger;

public class BaseTest {

    // WebDriver object used by all test classes
    public WebDriver driver;


    // =============================
    // Requirement Line:
    // Use @BeforeClass for environment setup
    // =============================
    
    @BeforeClass
    public void setupEnvironment() {
        
        System.out.println("Setting up test environment");
        
        Logger.getLogger(
        		"org.openqa.selenium.devtools")
        		.setLevel(Level.OFF);

		Logger.getLogger(
				"org.openqa.selenium.chromium")
				.setLevel(Level.OFF);
        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();
    }


    // =============================
    // Requirement Line:
    // Use @BeforeMethod to launch browser and open login page
    // =============================
    
    @BeforeMethod
    public void launchBrowser() {
        
        driver = new ChromeDriver();
        
        driver.manage().window().maximize();
        
        driver.get("https://the-internet.herokuapp.com/login");
        
        System.out.println("Browser Launched and Login Page Opened");
    }


    // =============================
    // Requirement Line:
    // Use @AfterMethod to close browser
    // =============================
    
    @AfterMethod
    public void closeBrowser(ITestResult result) {


        if(ITestResult.FAILURE == result.getStatus()) {

            ScreenshotUtil.captureScreenshot(
            driver,
            result.getName());

        }


        driver.quit();

        System.out.println("Browser Closed");

    }


    // =============================
    // Requirement Line:
    // Use @AfterClass for cleanup
    // =============================
    
    @AfterClass
    public void cleanupEnvironment() {
        
        System.out.println("Environment cleanup done");
    }

}
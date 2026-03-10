package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {


    WebDriver driver;


    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;

    }


    // ===============================
    // Page Elements (Locators)
    // ===============================

    By usernameField = By.id("username");

    By passwordField = By.id("password");

    By loginButton = By.cssSelector("button[type='submit']");

    By successMessage = By.id("flash");

    By errorMessage = By.id("flash");



    // ===============================
    // Page Actions
    // ===============================


    // Enter Username
    public void enterUsername(String username) {

        driver.findElement(usernameField).clear();

        driver.findElement(usernameField).sendKeys(username);

    }


    // Enter Password
    public void enterPassword(String password) {

        driver.findElement(passwordField).clear();

        driver.findElement(passwordField).sendKeys(password);

    }


    // Click Login Button
    public void clickLogin() {

        driver.findElement(loginButton).click();

    }



    // Combined Login Method
    public void login(String username, String password) {

        enterUsername(username);

        enterPassword(password);

        clickLogin();

    }



    // Get Success or Error Message

    public String getMessageText() {

        return driver.findElement(successMessage).getText();

    }



    // Get Current URL

    public String getCurrentURL() {

        return driver.getCurrentUrl();

    }


}
package com.wipro.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Day 34 - BasePage: parent class for all Page Objects
 * Initialises PageFactory and provides reusable wait utilities
 */
public class BasePage {

    protected WebDriver    driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
        // PageFactory initialises all @FindBy elements in the subclass
        PageFactory.initElements(driver, this);
    }
}

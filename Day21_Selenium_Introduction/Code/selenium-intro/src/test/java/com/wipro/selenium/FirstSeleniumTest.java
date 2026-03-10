package com.wipro.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Day 21 - First Selenium WebDriver test
 * Demonstrates: browser launch, navigation, basic element interaction
 */
public class FirstSeleniumTest extends TestBase {

    @Test(description = "Verify Google homepage title")
    public void testGoogleTitle() {
        // Navigate to URL
        driver.get("https://www.google.com");

        // Get and assert the page title
        String title = driver.getTitle();
        System.out.println("Page title: " + title);
        Assert.assertTrue(title.contains("Google"), "Title should contain 'Google'");
    }

    @Test(description = "Search on Google and verify results page")
    public void testGoogleSearch() {
        driver.get("https://www.google.com");

        // Locate the search box using By.name locator
        WebElement searchBox = driver.findElement(By.name("q"));

        // Type search query
        searchBox.sendKeys("Selenium WebDriver");
        searchBox.submit();  // press Enter / submit form

        // Wait for results and verify title changes
        String title = driver.getTitle();
        System.out.println("Results page title: " + title);
        Assert.assertTrue(title.contains("Selenium WebDriver"),
            "Results title should contain the search term.");
    }

    @Test(description = "Demonstrate browser navigation commands")
    public void testNavigation() {
        driver.get("https://www.google.com");
        System.out.println("Current URL: " + driver.getCurrentUrl());

        driver.navigate().to("https://www.selenium.dev");
        System.out.println("Navigated to: " + driver.getCurrentUrl());

        driver.navigate().back();
        System.out.println("After back: " + driver.getCurrentUrl());

        driver.navigate().forward();
        System.out.println("After forward: " + driver.getCurrentUrl());

        driver.navigate().refresh();
        System.out.println("After refresh: " + driver.getCurrentUrl());

        // Window info
        System.out.println("Window size: " + driver.manage().window().getSize());
    }
}

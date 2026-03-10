package com.wipro.tests;

import com.wipro.framework.BaseTest;
import com.wipro.framework.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Day 33 - Sample test extending BaseTest
 * Driver is managed entirely by BaseTest (framework handles setup/teardown)
 */
public class SampleTest extends BaseTest {

    @Test(description = "Verify SauceDemo title")
    public void testPageTitle() {
        DriverManager.getDriver().get("https://www.saucedemo.com");
        String title = DriverManager.getDriver().getTitle();
        System.out.println("Page title: " + title);
        Assert.assertEquals(title, "Swag Labs", "Title should match SauceDemo.");
    }

    @Test(description = "Verify URL after navigation")
    public void testCurrentUrl() {
        DriverManager.getDriver().get("https://www.saucedemo.com");
        String url = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(url.contains("saucedemo"), "URL should contain saucedemo");
    }
}

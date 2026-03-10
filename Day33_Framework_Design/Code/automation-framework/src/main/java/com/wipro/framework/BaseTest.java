package com.wipro.framework;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

/**
 * Day 33 - BaseTest: parent class for all test classes
 * Handles driver lifecycle via DriverManager
 */
public class BaseTest {

    @Parameters({"browser"})
    @BeforeMethod
    public void setUp(String browser) {
        DriverManager.initDriver(browser);
        System.out.println("Driver started for browser: " + browser);
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
        System.out.println("Driver closed.");
    }
}

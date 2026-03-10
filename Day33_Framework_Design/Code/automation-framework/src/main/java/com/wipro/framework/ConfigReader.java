package com.wipro.framework;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Day 33 - ConfigReader: reads config.properties to externalise test configuration
 * Avoids hardcoding URLs, browsers, credentials in test code
 */
public class ConfigReader {

    private static Properties props;

    static {
        try {
            props = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("config.properties not found: " + e.getMessage());
        }
    }

    public static String getBrowser()  { return props.getProperty("browser", "chrome"); }
    public static String getBaseUrl()  { return props.getProperty("base.url"); }
    public static String getUsername() { return props.getProperty("username"); }
    public static String getPassword() { return props.getProperty("password"); }
}

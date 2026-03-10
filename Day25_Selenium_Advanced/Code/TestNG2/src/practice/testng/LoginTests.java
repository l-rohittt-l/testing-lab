package practice.testng;

import org.testng.annotations.*;

public class LoginTests {

    @BeforeClass
    public void setup() {
        System.out.println("Browser opened");
    }

    @BeforeMethod
    public void beforeTest() {
        System.out.println("Navigate to login page");
    }

    @Test
    public void validLogin() {
        System.out.println("Valid login test");
    }

    @Test
    public void invalidLogin() {
        System.out.println("Invalid login test");
    }

    @AfterMethod
    public void afterTest() {
        System.out.println("Logout and clear data");
    }

    @AfterClass
    public void tearDown() {
        System.out.println("Browser closed");
    }
}

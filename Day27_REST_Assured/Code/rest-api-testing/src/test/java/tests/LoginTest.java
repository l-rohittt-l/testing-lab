package tests;

import api.UserAPI;
import base.BaseTest;
import io.restassured.response.Response;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testUserCreationAndLoginUI() {

        // -------- API CALL --------
        Response res = UserAPI.createUser("Rohit", "Tester");

        System.out.println(res.asPrettyString());

        Assert.assertEquals(res.statusCode(), 201);

        String usernameFromAPI = res.jsonPath().getString("title");
        Assert.assertNotNull(usernameFromAPI);

        // -------- UI TEST --------
        driver.get("https://practicetestautomation.com/practice-test-login/");

        driver.findElement(By.id("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("submit")).click();

        // -------- VALIDATION --------
        String successText = driver.findElement(By.tagName("h1")).getText();

        System.out.println("Success Message = " + successText);

        Assert.assertEquals(successText, "Logged In Successfully");

        System.out.println("API created title = " + usernameFromAPI);
    }
}
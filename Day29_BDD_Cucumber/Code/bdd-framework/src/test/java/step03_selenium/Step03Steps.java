package step03_selenium;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Step03Steps {

    WebDriver driver;

    @Given("I launch browser")
    public void launchBrowser() {
        driver = new ChromeDriver();
    }

    @Then("I open example site")
    public void openSite() {
        driver.get("https://example.com");
    }

    @And("I close browser")
    public void closeBrowser() {
        driver.quit();
    }
}
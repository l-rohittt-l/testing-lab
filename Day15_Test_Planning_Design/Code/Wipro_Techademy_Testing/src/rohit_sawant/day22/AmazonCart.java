package rohit_sawant.day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class AmazonCart {

    public static void main(String[] args) {

        System.out.println("STEP 1 → Launching browser");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        System.out.println("STEP 2 → Opening Amazon");
        driver.get("https://www.amazon.in");

        try {
            System.out.println("STEP 3 → Waiting for search box");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("twotabsearchtextbox")));

            System.out.println("PASS → Search box loaded");
        }
        catch (Exception e) {
            System.out.println("FAIL → Search box not found");
            e.printStackTrace();
        }

        try {
            System.out.println("STEP 4 → Searching laptop");

            driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop");
            driver.findElement(By.id("nav-search-submit-button")).click();

            System.out.println("PASS → Search submitted");
        }
        catch (Exception e) {
            System.out.println("FAIL → Search failed");
            e.printStackTrace();
        }

        // -------- FIXED LOCATOR --------
        By firstProduct = By.xpath("(//div[@data-component-type='s-search-result']//h2/a)[1]");

        try {
            System.out.println("STEP 5 → Waiting for first product");

            wait.until(ExpectedConditions.visibilityOfElementLocated(firstProduct));
            wait.until(ExpectedConditions.elementToBeClickable(firstProduct));

            System.out.println("PASS → First product found");

            String mainWindow = driver.getWindowHandle();

            driver.findElement(firstProduct).click();

            System.out.println("Clicked product. Waiting for tab switch...");

            // wait until new tab opens
            wait.until(driverInstance -> driverInstance.getWindowHandles().size() > 1);

            // switch to new tab
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(mainWindow)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }

            System.out.println("PASS → Switched to product tab");
        }
        catch (Exception e) {
            System.out.println("FAIL → Product click failed");
            e.printStackTrace();
        }

        try {
            System.out.println("STEP 6 → Waiting for Add to Cart");

            By addToCart = By.id("add-to-cart-button");

            wait.until(ExpectedConditions.visibilityOfElementLocated(addToCart));
            wait.until(ExpectedConditions.elementToBeClickable(addToCart));

            driver.findElement(addToCart).click();

            System.out.println("PASS → Added to cart");
        }
        catch (Exception e) {
            System.out.println("FAIL → Add to cart failed");
            e.printStackTrace();
        }

        try {
            System.out.println("STEP 7 → Opening cart");

            By cartBtn = By.id("nav-cart");

            wait.until(ExpectedConditions.elementToBeClickable(cartBtn));
            driver.findElement(cartBtn).click();

            System.out.println("PASS → Cart opened");
        }
        catch (Exception e) {
            System.out.println("FAIL → Cart open failed");
            e.printStackTrace();
        }

        System.out.println("STEP 8 → Closing browser");
        driver.quit();

        System.out.println("TEST FINISHED");
    }
}

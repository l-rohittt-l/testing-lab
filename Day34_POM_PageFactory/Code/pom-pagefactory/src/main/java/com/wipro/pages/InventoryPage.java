package com.wipro.pages;

import com.wipro.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Day 34 - InventoryPage: Page Object for SauceDemo product listing page
 */
public class InventoryPage extends BasePage {

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(className = "title")
    private WebElement pageTitle;

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public int getProductCount() {
        return productNames.size();
    }

    public List<String> getAllProductNames() {
        return productNames.stream()
            .map(WebElement::getText)
            .toList();
    }

    public boolean isProductPresent(String productName) {
        return productNames.stream()
            .anyMatch(e -> e.getText().equalsIgnoreCase(productName));
    }
}

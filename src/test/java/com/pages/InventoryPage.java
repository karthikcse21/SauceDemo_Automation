package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * InventoryPage - Page Object for SauceDemo inventory/products page.
 */
public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By backpackAddToCart  = By.id("add-to-cart-sauce-labs-backpack");
    private By backpackRemove     = By.id("remove-sauce-labs-backpack");
    private By cartBadge          = By.className("shopping_cart_badge");
    private By cartIcon           = By.className("shopping_cart_link");
    // IMPROVEMENT: Sort dropdown locator
    private By sortDropdown       = By.className("product_sort_container");
    // IMPROVEMENT: Page title locator
    private By pageTitle          = By.className("title");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        // FIX: WebDriverWait instead of Thread.sleep
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addBackpackToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(backpackAddToCart)).click();
    }

    // FIX: Replaced Thread.sleep(10000) with explicit wait
    public String getCartBadgeCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
        return driver.findElement(cartBadge).getText();
    }

    public void removeProductFromCart(String productName) {
        if (productName.equals("Sauce Labs Backpack")) {
            wait.until(ExpectedConditions.elementToBeClickable(backpackRemove)).click();
        }
    }

    public boolean isCartBadgeDisplayed() {
        return driver.findElements(cartBadge).size() > 0;
    }

    // IMPROVEMENT: Navigate to cart
    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }

    // IMPROVEMENT: Get inventory page title to verify correct page
    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    // IMPROVEMENT: Verify user is on inventory page
    public boolean isOnInventoryPage() {
        return driver.getCurrentUrl().contains("inventory");
    }

    // IMPROVEMENT: Get total number of products displayed
    public int getProductCount() {
        return driver.findElements(By.className("inventory_item")).size();
    }
}

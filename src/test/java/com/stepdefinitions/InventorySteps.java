package com.stepdefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.pages.InventoryPage;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * InventorySteps - Step definitions for Inventory/Cart features.
 * FIX: Renamed from Inventorysteps to InventorySteps (Java naming convention)
 */
public class InventorySteps {

    private WebDriver driver;
    private InventoryPage inventoryPage;

    // FIX: Driver is initialized inside the step (not at field level) to avoid NullPointerException
    private void initPage() {
        if (driver == null) {
            driver = Hooks.driver;
            inventoryPage = new InventoryPage(driver);
        }
    }

    @Given("user is logged into the application")
    public void user_is_logged_into_the_application() {
        // FIX: Driver safely initialized here, after @Before hook has set it
        initPage();
        // IMPROVEMENT: Assert we are actually on the inventory page
        Assert.assertTrue(
            "Expected to be on inventory page",
            inventoryPage.isOnInventoryPage()
        );
    }

    @When("user clicks add to cart for {string}")
    public void user_clicks_add_to_cart_for(String productName) {
        initPage();
        inventoryPage.addBackpackToCart();
    }

    @Then("the cart badge should show {string}")
    public void the_cart_badge_should_show(String expectedCount) {
        initPage();
        String actualCount = inventoryPage.getCartBadgeCount();
        Assert.assertEquals(
            "Cart badge count mismatch. Expected: " + expectedCount + " but got: " + actualCount,
            expectedCount,
            actualCount
        );
    }

    // IMPROVEMENT: Verify inventory page title
    @Then("the inventory page title should be {string}")
    public void the_inventory_page_title_should_be(String expectedTitle) {
        initPage();
        Assert.assertEquals(expectedTitle, inventoryPage.getPageTitle());
    }

    // IMPROVEMENT: Verify product count on page
    @Then("the inventory page should display {int} products")
    public void the_inventory_page_should_display_products(int expectedCount) {
        initPage();
        Assert.assertEquals(expectedCount, inventoryPage.getProductCount());
    }
}

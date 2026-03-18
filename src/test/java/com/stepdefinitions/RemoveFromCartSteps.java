package com.stepdefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.pages.InventoryPage;

import hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * RemoveFromCartSteps - Step definitions for Remove from Cart feature.
 * FIX: InventoryPage was initialized at field level (before @Before runs) causing NullPointerException.
 *      Moved initialization inside methods.
 */
public class RemoveFromCartSteps {

    private WebDriver driver;
    private InventoryPage inventoryPage;

    // FIX: Lazy init - driver is guaranteed to exist when steps run
    private void initPage() {
        if (driver == null) {
            driver = Hooks.driver;
            inventoryPage = new InventoryPage(driver);
        }
    }

    @When("user clicks remove for {string}")
    public void user_clicks_remove_for(String productName) {
        initPage();
        inventoryPage.removeProductFromCart(productName);
    }

    @Then("the cart badge should disappear")
    public void cart_badge_should_disappear() {
        initPage();
        Assert.assertFalse(
            "Cart badge is still visible after removal",
            inventoryPage.isCartBadgeDisplayed()
        );
    }
}

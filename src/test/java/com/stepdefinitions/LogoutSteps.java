package com.stepdefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.pages.LogoutPage;

import hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * LogoutSteps - Step definitions for Logout feature.
 * FIX: LogoutPage was initialized at field level causing NullPointerException.
 */
public class LogoutSteps {

    private WebDriver driver;
    private LogoutPage logoutPage;

    // FIX: Lazy init - ensures driver is set by @Before hook before use
    private void initPage() {
        if (driver == null) {
            driver = Hooks.driver;
            logoutPage = new LogoutPage(driver);
        }
    }

    @When("user clicks the menu button")
    public void user_clicks_the_menu_button() {
        initPage();
        logoutPage.clickMenu();
    }

    @When("user clicks logout")
    public void user_clicks_logout() {
        initPage();
        logoutPage.clickLogout();
    }

    @Then("user should see the login page")
    public void user_should_see_the_login_page() {
        initPage();
        // IMPROVEMENT: Exact URL check instead of partial contains
        Assert.assertTrue(
            "Expected to be on login page but URL was: " + driver.getCurrentUrl(),
            logoutPage.isOnLoginPage()
        );
    }
}

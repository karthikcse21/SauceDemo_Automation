package com.stepdefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.pages.LoginPage;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * LoginSteps - Step definitions for Login feature.
 * FIX: Renamed from loginsteps to LoginSteps (Java naming convention)
 */
public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;

    @Given("user navigates to the SauceDemo login page")
    public void user_navigates_to_the_sauce_demo_login_page() {
        driver = Hooks.driver;
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {
        loginPage.enterUsername(username);
    }

    @When("user enters password {string}")
    public void user_enters_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        loginPage.clickLogin();
    }

    @Then("user should be redirected to the inventory page")
    public void user_should_be_redirected_to_the_inventory_page() {
        // FIX: Removed driver.quit() from step definition (was killing browser mid-test)
        // IMPROVEMENT: Added proper URL assertion instead of just printing
        Assert.assertTrue(
            "Expected to be on inventory page but URL was: " + driver.getCurrentUrl(),
            loginPage.isLoginSuccessful()
        );
    }

    // IMPROVEMENT: Step for invalid login error message assertion
    @Then("user should see an error message {string}")
    public void user_should_see_an_error_message(String expectedError) {
        Assert.assertTrue("Error message not displayed", loginPage.isErrorDisplayed());
        Assert.assertTrue(
            "Expected error: " + expectedError + " but got: " + loginPage.getErrorMessage(),
            loginPage.getErrorMessage().contains(expectedError)
        );
    }
}

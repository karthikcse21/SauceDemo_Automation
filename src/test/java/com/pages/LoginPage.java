package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * LoginPage - Page Object for SauceDemo login page.
 */
public class LoginPage {

    private WebDriver driver;

    // Locators
    private By usernameField  = By.id("user-name");
    private By passwordField  = By.id("password");
    private By loginButton    = By.id("login-button");
    // IMPROVEMENT: Added error message locator for negative test assertions
    private By errorMessage   = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String user) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(pass);
    }

    public void clickLogin() {
        // FIX: Removed misplaced implicitlyWait from here (moved to DriverFactory)
        driver.findElement(loginButton).click();
    }

    // IMPROVEMENT: Reusable full login method
    public void loginToApplication(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    // IMPROVEMENT: Verify successful login by checking URL
    public boolean isLoginSuccessful() {
        return driver.getCurrentUrl().contains("inventory");
    }

    // IMPROVEMENT: Get error message text for invalid login assertions
    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    // IMPROVEMENT: Check if error message is displayed
    public boolean isErrorDisplayed() {
        return driver.findElements(errorMessage).size() > 0;
    }
}

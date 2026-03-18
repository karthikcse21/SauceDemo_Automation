package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * LogoutPage - Page Object for SauceDemo logout actions.
 */
public class LogoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By menuButton   = By.id("react-burger-menu-btn");
    private By logoutLink   = By.id("logout_sidebar_link");

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
    }

    public void clickLogout() {
        // Wait for sidebar to slide open before clicking logout
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    // IMPROVEMENT: Verify user is back on login page
    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().equals("https://www.saucedemo.com/");
    }
}

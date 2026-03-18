package hooks;

import java.io.ByteArrayInputStream;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.pages.LoginPage;
import com.utils.LoggerUtil;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

/**
 * Hooks - Cucumber lifecycle hooks for setup and teardown.
 */
public class Hooks {

    // Kept as static so step definitions can access driver easily
    public static WebDriver driver;

    @Before(order = 0)
    public void setup() {
        driver = DriverFactory.initDriver();
        LoggerUtil.info("Browser launched successfully");
    }

    /**
     * Pre-condition hook: Logs in before scenarios tagged @loggedin
     * order=1 ensures this runs AFTER browser is launched (order=0)
     */
    @Before(value = "@loggedin", order = 1)
    public void loginBeforeScenario() {
        driver.get("https://www.saucedemo.com/");
        LoggerUtil.info("Navigating to SauceDemo for pre-login");

        LoginPage login = new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        LoggerUtil.info("Pre-login completed for @loggedin scenario");
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                LoggerUtil.info("Scenario FAILED: " + scenario.getName() + " - capturing screenshot");

                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

                // Attach to Cucumber / Extent Report
                scenario.attach(screenshot, "image/png", "Failed Screenshot - " + scenario.getName());

                // Attach to Allure Report
                Allure.addAttachment(
                    "Failure Screenshot: " + scenario.getName(),
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    "png"
                );
            } else {
                LoggerUtil.info("Scenario PASSED: " + scenario.getName());
            }
        } catch (Exception e) {
            LoggerUtil.info("Screenshot capture failed: " + e.getMessage());
        } finally {
            // FIX: Use DriverFactory.quitDriver() for proper ThreadLocal cleanup
            DriverFactory.quitDriver();
            LoggerUtil.info("Browser closed");
        }
    }
}

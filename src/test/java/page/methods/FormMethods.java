package page.methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import page.objects.FormObjects;
import page.steps.Hooks;

import java.time.Duration;

public class FormMethods
{
    private static final Logger logger = LoggerFactory.getLogger(FormMethods.class);

    public static void enterUrl(String url, WebDriver driver) {
        try {
            logger.info("Navigating to URL: {}", url);
            driver.get(url);
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.presenceOfElementLocated(By.id("someElementOnPage")));
        } catch (Exception e) {
            logger.error("Failed to navigate to URL: {}", url, e);
        }
    }

    public static void performLogin(WebDriver driver, String username, String password) {
        try {
            logger.info("Attempting login with username: {}", username);
         driver.findElement(FormObjects.USER_NAME).sendKeys(username);
          driver.findElement(FormObjects.PASSWORD).sendKeys(password);
            logger.info("Login submitted for username: {}", username);
        } catch (Exception e) {
            logger.error("Login failed for username: {}", username, e);
            throw e;
        }
    }

    public static void verifyDashboardPage(WebDriver driver) {
        try {
            logger.info("Verifying dashboard page visibility.");
            boolean isDashboardVisible = !driver.findElements(By.id("someDashboardElement")).isEmpty();
            if (!isDashboardVisible) {
                logger.error("Dashboard page is not displayed.");
                throw new AssertionError("Dashboard page is not displayed.");
            }
            logger.info("Dashboard page is displayed.");
        } catch (Exception e) {
            logger.error("Error verifying dashboard page.", e);
            throw e;
        }
    }
}

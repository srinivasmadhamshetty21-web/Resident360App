package utils;

import config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * WaitHelper - All wait methods in one place
 * Always use these methods instead of Thread.sleep()
 * Thread.sleep() is only used in hardWait() for rare cases
 */
public class WaitHelper {

    private AndroidDriver driver; 
	private WebDriverWait wait;

    public WaitHelper(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    // Wait until element is visible on screen
    public WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Wait until element is clickable
    public WebElement waitForElementClickable(By locator, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver,
                Duration.ofSeconds(timeoutSeconds));
        return customWait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Wait until element disappears - useful for loading spinners
    public boolean waitForElementToDisappear(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // Wait with custom timeout override
    public WebElement waitForElementVisible(By locator, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver,
                Duration.ofSeconds(timeoutSeconds));
        return customWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    public List<WebElement> waitForAllElementsVisible(By locator, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver,
                Duration.ofSeconds(timeoutSeconds));
        return customWait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    // Safe check - returns true/false without throwing exception
    public boolean isElementPresent(By locator, int timeoutSeconds) {
        try {
            waitForElementVisible(locator, timeoutSeconds);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    
}

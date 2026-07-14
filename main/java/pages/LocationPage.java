package pages;

import io.appium.java_client.android.AndroidDriver;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import utils.WaitHelper;

/**
 * LocationPage - Handles both Location screens
 * Screen 1: "Your Location?" - Allow Location Access button
 * Screen 2: Map screen - Selected Address + Confirm Location button
 * Both screens appear only after first time registration
 */
public class LocationPage {

	
    private AndroidDriver driver;
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(LocationPage.class);

    // Screen 1 - Your Location screen
    private By yourLocationTitle    = By.xpath(
            "//android.widget.TextView[@text='Your Location?']");
    private By allowLocationButton  = By.xpath(
            "//*[@content-desc='Allow Location Access']");
    private By allowPermissionButton  = By.xpath(
            "//*[@resource-id=\"com.android.packageinstaller:id/permission_allow_button\"]");

    // Screen 2 - Map screen
    private By selectedAddressText  = By.xpath(
            "//android.widget.TextView[@text='Selected Address']");
    private By confirmLocationButton = By.xpath(
            "//*[@content-desc='Confirm Location']");

    public LocationPage(AndroidDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }

    // =============================================
    // VERIFICATION
    // =============================================

    public boolean isYourLocationScreenDisplayed() {
        // Wait up to 20 seconds for Your Location screen
        return waitHelper.isElementPresent(yourLocationTitle, 20);
    }

    public boolean isLocationMapScreenDisplayed() {
        // Wait up to 30 seconds for map to load
        // Map needs GPS + network so takes longer than normal screens
        return waitHelper.isElementPresent(selectedAddressText, 30);
    }

    // =============================================
    // ACTIONS
    // =============================================

    public void clickAllowLocationAccess() {
        log.info("Clicking Allow Location Access");
        // Wait for Your Location screen to be ready first
        waitHelper.waitForElementVisible(yourLocationTitle, 20);
        waitHelper.waitForElementClickable(allowLocationButton, 20).click();
        log.info("Allow Location Access clicked");
    }

    public void clickAllowPermissionButton() {
        log.info("Clicking Allow Permission Button");
        // Wait for Your Location screen to be ready first
       // waitHelper.waitForElementVisible(yourLocationTitle, 20);
        waitHelper.waitForElementClickable(allowPermissionButton, 20).click();
        log.info("Allow Location Access clicked");
    }
    public void clickConfirmLocation() {
        log.info("Waiting for map to fully load and address to be detected");
        // Wait for Selected Address text - confirms map loaded and GPS found location
        waitHelper.waitForElementVisible(selectedAddressText, 30);
        log.info("Map loaded - clicking Confirm Location");
        // Wait for button to be clickable after address loads
        waitHelper.waitForElementClickable(confirmLocationButton, 30).click();
        log.info("Confirm Location clicked");
    }

    // =============================================
    // COMBINED FLOW
    // Handles entire location flow from Your Location screen to Home screen
    //Benifit when later wants to use single method
    // =============================================
    public void handleLocationFlow() {
        // Step 1 - Wait for Your Location screen and click Allow
        clickAllowLocationAccess();
       // if{allowPermissionButton.
        //	 clickAllowPermissionButton();
       // }
        List<WebElement> elements = driver.findElements(By.xpath(
                "//*[@resource-id=\"com.android.packageinstaller:id/permission_allow_button\"]"));
	     if (elements.size() > 0)
	      {
	    	    elements.get(0).click();
	       }
        // Step 2 - Wait for map to load and confirm location
        clickConfirmLocation();
        log.info("Location flow completed");
    }
}
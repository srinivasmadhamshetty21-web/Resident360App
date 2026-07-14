package pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import utils.ExtentReportManager;
import utils.WaitHelper;

/**
 * RegistrationPage - Page Object for Registration Screen
 *
 * LOCATORS - Found via Appium Inspector on RMX2030 Android 10
 * Fields: Name, Email, MPIN (4 digit boxes same as OTP)
 * All fields are mandatory
 * After successful registration → Location screen appears
 */
public class RegistrationPage {

    private AndroidDriver driver;
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(RegistrationPage.class);

    // Registration Screen
    private By registrationTitle = By.xpath("//*[@text='REGISTRATION']");
    private By nameField         = By.xpath("//*[@text='Name']");
    private By emailField        = By.xpath("//*[@text='Mail']");
   

    // MPIN - same otp-input resource-id as login OTP field
    // Uses pressKey() approach same as OTP - sendKeys() does not work on box fields
    private By mpinField         = By.xpath("(//*[@resource-id='otp-input'])[1]");

    // Register button - identified by content-desc
    private By registerButton    = By.xpath("//*[@text='REGISTER']");

    public RegistrationPage(AndroidDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }

    // =============================================
    // ACTIONS
    // =============================================

    public void enterName(String name) {
        log.info("Entering name: " + name);
        ExtentReportManager.getTest().info("Entered Name: " + name);
        waitHelper.waitForElementVisible(nameField).clear();
        driver.findElement(nameField).sendKeys(name);
        dismissKeyboard(); // dismiss after typing name
    }

    public void enterEmail(String email) {
        log.info("Entering email: " + email);
        waitHelper.waitForElementVisible(emailField, 40);
        waitHelper.waitForElementVisible(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
        ExtentReportManager.getTest().info("Entered Email: " + email);
        dismissKeyboard(); // dismiss after typing name
    }

    public void enterMPIN(String mpin) {
        log.info("Entering MPIN: " + mpin);
        // Same pressKey() approach as OTP - works on 4-box input fields
        WebElement firstBox = waitHelper.waitForElementVisible(mpinField, 20);
        firstBox.click();
        for (char digit : mpin.toCharArray()) {
            driver.pressKey(new KeyEvent(AndroidKey.valueOf("DIGIT_" + digit)));
        }
        ExtentReportManager.getTest().info("Entered MPin: " + mpin);
        dismissKeyboard(); // dismiss after typing name
    }

    public void clickRegister() {
        log.info("Clicking REGISTER button");
        ExtentReportManager.getTest().info("Register Button is clicked");
        waitHelper.waitForElementClickable(registerButton,20).click();
    }

    // =============================================
    // VERIFICATION
    // =============================================

    public boolean isRegistrationPageDisplayed() {
        return waitHelper.isElementPresent(registrationTitle,20);
    }

    public boolean isNameFieldDisplayed() {
        return waitHelper.isElementPresent(nameField,20);
        
    }

    public boolean isEmailFieldDisplayed() {
        return waitHelper.isElementPresent(emailField,20);
        
    }

    public boolean isMPINFieldDisplayed() {
        return waitHelper.isElementPresent(mpinField,20);
    }

    // =============================================
    // COMBINED FLOW
    // Use when registration is just a precondition, not what is being tested
    // =============================================
    public void registerWithValidData(String name, String email, String mpin) {
        enterName(name);
        enterEmail(email);
        enterMPIN(mpin);
        clickRegister();
        log.info("Registration flow completed for: " + email);
    }
    
 // Dismiss keyboard if it is open
    public void dismissKeyboard() {
        try {
            driver.hideKeyboard();
            log.info("Keyboard dismissed");
        } catch (Exception e) {
            log.info("Keyboard was not open - continuing");
        }
    }
}

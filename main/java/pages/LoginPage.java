package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

import java.time.Duration;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.StartAppium;
import config.ConfigReader;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.nativekey.PressesKey;
import io.appium.java_client.android.AndroidMobileCommandHelper;
import utils.ExtentReportManager;
import utils.WaitHelper;

/**
 * LoginPage - Page Object for Login Screen
 *
 * LOCATORS FOUND USING APPIUM INSPECTOR ON REAL DEVICE (RMX2030 - Android 10)
 *
 * Notes:
 * - No resource-ids on login screen elements, using xpath with text
 * - SEND OTP button text is not clickable, using parent (..)
 * - OTP field has resource-id "otp-input" - send all 4 digits at once
 * - NEXT button identified by content-desc
 * - REGISTRATION title used to verify successful login
 */
public class LoginPage {

	//public StartAppium startAppium;
    private AndroidDriver driver;     
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    // =============================================
    // LOCATORS - Real locators from your app
    // =============================================

    // Login Screen
   // private By mobileNumberField = By.xpath("//android.widget.EditText[@text=\"Enter phone number\"]");
    //private By sendOtpButton     = By.xpath("//android.widget.TextView[@text='SEND OTP']/..");

    public By arrayLink     = By.xpath("//*[@text='']");
    private By getStartedLink     = By.xpath("//*[@text='GET STARTED']");
    private By countryCodeField = By.xpath("//*[@text='']");
    public By mobileNumberField = By.xpath("//*[@text ='Enter mobile number']");
    private By sendOtpButton     = By.xpath("//*[contains(@text, 'SEND OTP')]");
    
    // OTP Screen
    private By otpField = By.xpath("(//*[contains(@resource-id,'otp-input')])[1]");
    private By verifyOtpButton   = By.xpath("//*[@content-desc='NEXT']");

    // Registration screen title - confirms successful login
    private By registrationTitle = By.xpath("//*[@text='REGISTRATION']");
    
    public By errorMessage = By.xpath("//*[@resource-id='toastText1']");

    // =============================================
    // CONSTRUCTOR
    // =============================================
    public LoginPage(AndroidDriver driver) {  
    	
         this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }
    
    // =============================================
    // INDIVIDUAL ACTIONS
    // =============================================

    public void enterMobileNumber(String number) {
        log.info("Entering mobile number: " + number);
        waitHelper.waitForElementVisible(mobileNumberField,3).clear();
        driver.findElement(mobileNumberField).sendKeys(number);
    }

    public void clickSendOTP() {
        log.info("Clicking SEND OTP");
        waitHelper.waitForElementClickable(sendOtpButton,3).click();
    }
    
    public void clickCountryCode() {
        log.info("Clicking Country Code");
        waitHelper.waitForElementClickable(countryCodeField,5).click();
    }
    
    public void clickArrayLink() {
        log.info("Clicking Array Link");
        waitHelper.waitForElementClickable(arrayLink,5).click();
    }
    public void clickGetStaredLink() {
        log.info("Clicking Get Started Link");
        waitHelper.waitForElementClickable(getStartedLink,5).click();
    }
    public void refreshApp(String packageName) {

        driver.terminateApp(packageName);

        driver.activateApp(packageName);
    }
    public void errorMessageValidation(String expectedMessage, By xpath) {
    	 // Error Message validation        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement toastElement = wait.until(
                ExpectedConditions.presenceOfElementLocated(xpath));
        String ActualMessage = toastElement.getAttribute("name");
        //String expectedText = "Enter a valid phone number";
        String expectedText = expectedMessage;
        ExtentReportManager.getTest().info("Expected Error message: "+expectedText);
        ExtentReportManager.getTest().info("Actual Error message: "+ActualMessage);
        Assert.assertEquals(ActualMessage.trim(), expectedText);
        
    }
    
    public void enterOTP_old(String otp) {
        log.info("Entering OTP: " + otp);
        // Clicks first box and types - Appium fills all 4 boxes automatically
      //  waitHelper.waitForElementVisible(otpField).sendKeys(otp);
        waitHelper.waitForElementVisible(otpField).clear();
     //   List<WebElement> otpFields = driver.findElements(By.xpath("//*[@resource-id=\"otp-input\"]"));
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getImplicitWait()));
        log.info("Reached after wait");
       // otp = 1;
        driver.findElement(otpField).sendKeys(otp);
       /* for(int otpPos = 1; otpPos < 1; otpPos++) 
        	{
        	 log.info("Entered into for loop");
        	// driver.findElement(By.xpath("(//*[contains(@resource-id,'otp-input')])["+i+"]")).sendKeys("1");
        	 driver.findElement(otpField).sendKeys(otp);
        	// (//*[contains(@resource-id,'otp-input')])[1]
        	///// log.info("aftre entering first value for OtP");
        	}*/
        
      //  driver.findElement(By.xpath("(//*[@resource-id=\"otp-input\"])[i]")).sendKeys("1");

//        for (int i = 1; i < otpFields.size(); i++) {
//            otpFields.get(i).sendKeys(String.valueOf(otp.charAt(i)));
//        }
    }
    /*
    public void enterOTP(String otp) {
        log.info("Entering OTP: " + otp);
        // Clicks first box and types - Appium fills all 4 boxes automatically
         waitHelper.waitForElementVisible(otpField).clear();
         waitHelper.waitForElementVisible(otpField).sendKeys(otp);
         driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getImplicitWait()));
        log.info("Reached after wait");
        // driver.findElement(otpField).sendKeys(otp);
        }
    */
    
    // send keys not working here. so have to use androidKey

    public void enterOTP(String otp) {

        WebElement firstBox =
                waitHelper.waitForElementVisible(otpField, 20);

        firstBox.click();   // activate OTP input
         for (char digit : otp.toCharArray()) {

            switch (digit) {
                case '0': driver.pressKey(new KeyEvent(AndroidKey.DIGIT_0)); break;
                case '1': driver.pressKey(new KeyEvent(AndroidKey.DIGIT_1)); break;
                case '2': driver.pressKey(new KeyEvent(AndroidKey.DIGIT_2)); break;
                case '3': driver.pressKey(new KeyEvent(AndroidKey.DIGIT_3)); break;
                case '4': driver.pressKey(new KeyEvent(AndroidKey.DIGIT_4)); break;
                case '5': driver.pressKey(new KeyEvent(AndroidKey.DIGIT_5)); break;
                case '6': driver.pressKey(new KeyEvent(AndroidKey.DIGIT_6)); break;
                case '7': driver.pressKey(new KeyEvent(AndroidKey.DIGIT_7)); break;
                case '8': driver.pressKey(new KeyEvent(AndroidKey.DIGIT_8)); break;
                case '9': driver.pressKey(new KeyEvent(AndroidKey.DIGIT_9)); break;
                
           
            }
        }
    
    }
   
    public void clickVerifyOTP() {
        log.info("Clicking NEXT/Verify OTP");
        waitHelper.waitForElementClickable(verifyOtpButton,10).click();
    }

    // =============================================
    // VERIFICATION METHODS
    // =============================================

    public boolean isRegistrationScreenDisplayed() {
        return waitHelper.isElementPresent(registrationTitle,20);
    }

    public boolean isOnLoginScreen() {
        return waitHelper.isElementPresent(mobileNumberField,20);
    }

    public boolean isOnOTPScreen() {
        return waitHelper.isElementPresent(otpField,20);
    }
    
    public void waitForOTPScreen() {
        waitHelper.waitForElementVisible(otpField);
    }
    
    public void waitForRegistrationScreen() {
        waitHelper.waitForElementVisible(registrationTitle);
    }

    // =============================================
    // COMBINED FLOW
    // Use this when login is just a precondition (not what you're testing)
    // =============================================
    public void loginWithValidCredentials(String mobileNumber, String otp) {
        enterMobileNumber(mobileNumber);
         clickSendOTP();
        //waitHelper.hardWait(2);
        enterOTP(otp);
        clickVerifyOTP();
     //   ExtentReportManager.getTest().info("Entered OTP is verified: ");
        //waitHelper.hardWait(2);
        log.info("Login flow completed for: " + mobileNumber);
    }
}

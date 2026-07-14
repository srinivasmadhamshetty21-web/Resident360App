package pages;

import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import utils.ExtentReportManager;
import utils.WaitHelper;

/**
 * HomePage - Page Object for Home Screen
 *
 * LOCATORS - Found via Appium Inspector on RMX2030 Android 10
 * "COMMUNITY BUZZ" text used for verification - stable, always present,
 * Position may change but text never changes - safe to use
 */
public class HomePage {

	private AndroidDriver driver;  
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(HomePage.class);

    // Stable element - text based, position independent
    private By communityBuzzText = By.xpath("//android.widget.TextView[@text='COMMUNITY BUZZ']");
    
    // profile icon - not stable need to change in future to accesibility Id
 // Using index [1] since it is always the first clickable element on home screen
   // private By profileIcon = By.xpath(
    //	    "(//android.view.ViewGroup[@clickable='true' and @focusable='true'])[1]");
    
    private By profileIcon = By.xpath("(//android.view.ViewGroup[@clickable='true'])[1]");
    
    // Logout button
    private By logoutButton = By.xpath(
    	    "//*[contains(@content-desc, 'Logout')]");
    
    //Event button
    private By eventButton = By.xpath("//*[@content-desc=', Events']");
  
    //Gallery button
    private By galleryButton = By.xpath("//*[@text='']");
    
    //Noticies button
    private By noticesButton = By.xpath("//*[@content-desc=', Notices']");
    
    //SOS button
    private By sosButton = By.xpath("//*[@content-desc='SOS, SOS']");
    
    private By communityDropdown = By.xpath("(//*[@clickable='true'])[2]");
   
    private By addCommunityButton = By.xpath("//*[@text='Add Community']");
    
    private By addCommunity = By.xpath("//*[@content-desc='Community']");
    
    private By communityNameEditBox = By.xpath("//*[@text='Community Name*']");
    
    private By createcommunityButton = By.xpath("//*[contains(@text,'CREATE COMMUNITY')]");
    private By searchOrCreateCommunityButton = By.xpath("//*[@text='SEARCH / CREATE COMMUNITY']");
   
    //Add comminty by using drop down
        
    private By dropdown=By.xpath("//*[contains(@content-desc,'Add Your First Community')]");
    //click the add community from Dropdown
    private By addcommunityFromDropdown =By.xpath("//*[@text='+ Add community']");
   
  
  
   public HomePage(AndroidDriver driver) { 
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
       
    }

    // =============================================
    // VERIFICATION
    // =============================================

    public boolean isHomeScreenDisplayed() {
        log.info("Checking if Home screen is displayed");
        return waitHelper.isElementPresent(communityBuzzText,20);
    }
    
 // ACTION Methods
    // =============================================

    public void clickProfileIcon() {
        log.info("Clicked profile icon");
        ExtentReportManager.getTest().info("Clicked profile icon ");
        waitHelper.waitForElementClickable(profileIcon,10).click();
    }

    public void clickEventButton() {
        log.info("Clicking Event");
        ExtentReportManager.getTest().info("Clicking Event: ");
        waitHelper.waitForElementClickable(eventButton,10).click();
    }
    
    public void clickGalleryButton() {
        log.info("Clicking Gallery");
        ExtentReportManager.getTest().info("Clicking Gallery: ");
        waitHelper.waitForElementClickable(galleryButton,10).click();
    }
    
    public void clickNoticesButton() {
        log.info("Clicking Notices");
        ExtentReportManager.getTest().info("Clicked on Notice button");
        waitHelper.waitForElementClickable(galleryButton,10).click();
    }
    
    public void clickSOSButton() {
        log.info("Clicking SOS");
        ExtentReportManager.getTest().info("Clicked on SOS");
        waitHelper.waitForElementClickable(sosButton,10).click();
    }
    
    public void clickLogout() {
        log.info("Clicking Logout");
        ExtentReportManager.getTest().info("Clicked Logout button");
        waitHelper.waitForElementClickable(logoutButton,10).click();
    }
    public void clickLogoutOnPopup() {
        log.info("Clicking Logout on popup");
        ExtentReportManager.getTest().info("Clicked Logout on poup");
        waitHelper.waitForElementClickable(logoutButton,5).click();
    }
    
    public void clickAddCommunityButton() {
        log.info("Clicking Add Coomunity Button");
        ExtentReportManager.getTest().info("Clicked Add Community button");
        waitHelper.waitForElementClickable(addCommunityButton,10).click();
    }
    
    public void clickAddCommunity() {
        log.info("Clicking Add Coomunity Button");
       ExtentReportManager.getTest().info("Clicked on Community Image");
        waitHelper.waitForElementClickable(addCommunity,5).click();
    }
   
    public void clickAddCommunityFromDropDown() {
        log.info("Clicking Add Community Button from Dropdown");
       ExtentReportManager.getTest().info("Clicking Add Community Button from Dropdown");
        waitHelper.waitForElementClickable(dropdown,5).click();
        waitHelper.waitForElementClickable(addcommunityFromDropdown,3).click();
    }
    
    public void enterCommunityName(String communityName) {
        log.info("Entering Community Name: " + communityName);
        ExtentReportManager.getTest().info("Entered Community Name: "+ communityName);
        WebElement editBox = driver.findElement(communityNameEditBox);
        editBox.click();
        waitHelper.waitForElementVisible(communityNameEditBox,3).clear();
        driver.findElement(communityNameEditBox).sendKeys(communityName);
    }
    
    public void clickCreateCommunity() {
        log.info("Clicking Create Community Button");
        ExtentReportManager.getTest().info("Clicked on Create Community Button");
       // waitHelper.waitForElementVisible(createcommunityButton,3).clear();
        waitHelper.waitForElementClickable(createcommunityButton,5).click();
    }
    
    public void clickSearchOrtButton() {
        log.info("Clicking Event");
        ExtentReportManager.getTest().info("Clicking Event: ");
        waitHelper.waitForElementClickable(eventButton,10).click();
    }
    
    // Combined logout flow
    public void logout() {
        clickProfileIcon();
        //waitHelper.waitForElementVisible(logoutButton);
        clickLogout();
        clickLogoutOnPopup();
        log.info("Logout completed");
    }
}

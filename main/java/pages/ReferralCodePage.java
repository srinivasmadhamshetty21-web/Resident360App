package pages;

import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;

import utils.ExtentReportManager;
import utils.WaitHelper;

/**
 * EventPage - Page Object for Referral Code Screen
 *
  */
public class ReferralCodePage {

	private AndroidDriver driver;  
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(ReferralCodePage.class);

    private By pageTitle = By.xpath("//*[@text='Referral Code']");
    private By referralCode = By.xpath("//*[contains(@text,'refferal code')]");
    private By nextButton = By.xpath("//*[@text='NEXT']");
    private By searchOrCommunitytButton = By.xpath("//*[@text='SEARCH / CREATE COMMUNITY']");
  

    
  
   public ReferralCodePage(AndroidDriver driver) { 
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
       
    }

    // =============================================
    // VERIFICATION
    // =============================================
   public boolean isReferralCodeScreenDisplayed() {
       log.info("Checking if Home screen is displayed");
       return waitHelper.isElementPresent(pageTitle,20);
   }
  
    
 // ACTION Methods
    // =============================================

   public void clickNextButton() {
       log.info("Clicking Next Button");
      ExtentReportManager.getTest().info("Clicked Next Button");
       waitHelper.waitForElementClickable(nextButton,5).click();
   }
   
   public void clickSearchOrCreateCommunityButton() {
       log.info("Clicking Search Or CreateCommunity Button");
      ExtentReportManager.getTest().info("Clicked Search Or CreateCommunity Button");
       waitHelper.waitForElementClickable(searchOrCommunitytButton,5).click();
   }
   public void enterReferralCode(String refCode) {
       log.info("Entering referral Code: " + referralCode);
       ExtentReportManager.getTest().info("Entered referralCode: " + referralCode);
       waitHelper.waitForElementVisible(referralCode,5).clear();
       driver.findElement(referralCode).sendKeys(refCode);
   }
   
   public void fillReferralCodePage(String referralCode)
   {
	   if(referralCode!=null) {
		   enterReferralCode(referralCode);
		   clickNextButton();
	   }
	   else
	   {
		   clickSearchOrCreateCommunityButton();
	   }
   }
}

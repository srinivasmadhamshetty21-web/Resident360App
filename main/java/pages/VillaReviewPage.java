package pages;

import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import utils.ExtentReportManager;
import utils.WaitHelper;

/**
 * EventPage - Page Object for Villa Review Screen
 *
  */
public class VillaReviewPage {

	public AndroidDriver driver;  
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(VillaReviewPage.class);
    
    //==========================================
    //Locators
    //===========================================
    
    //public By nextButton = By.xpath("//*[@text='NEXT' or @content-desc='NEXT']");
    public By pageTitle = By.xpath("//*[@text='Villa Review']");
    public By nextButton = By.xpath("//*[@text='NEXT']");
    private By selectVillaButton = By.xpath("//*[@text='SELECT VILLA']");
 
   public VillaReviewPage(AndroidDriver driver) { 
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
       
    }

    // =============================================
    // VERIFICATION
    // =============================================

   public boolean isVillaReviewScreenDisplayed() {
       log.info("Checking if Villa Review screen is displayed");
       return waitHelper.isElementPresent(pageTitle,10);
   }
   
    
 // ACTION Methods
    // =============================================

   public void clickNextButton() {
       log.info("Clicking Next Button");
       ExtentReportManager.getTest().info("Clicking Next Button");
       waitHelper.waitForElementClickable(nextButton,5).click();
       //driver.findElement(nextButton).click();
     }
   public void clickSelectVillaButton() {
       log.info("Clicking SelectVilla Button");
       ExtentReportManager.getTest().info("Clicking Select Villa Button");
       waitHelper.waitForElementClickable(selectVillaButton,5).click();
      // driver.findElement(selectVillaButton).click();
     }
}


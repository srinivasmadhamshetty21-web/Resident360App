package pages;

import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;

import utils.ExtentReportManager;
import utils.WaitHelper;

/**
 * EventPage - Page Object for Upload Community Screen
 *
  */
public class UploadCommunityPage {

	private AndroidDriver driver;  
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(UploadCommunityPage.class);

    private By uploadCommunityButton = By.xpath("//*[@text='UPLOAD COMMUNITY']");
    private By selectCommunityButton = By.xpath("//*[@text='SELECT COMMUNITY']");
    
  
   public UploadCommunityPage(AndroidDriver driver) { 
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
       
    }

    // =============================================
    // VERIFICATION
    // =============================================

   public boolean isUploadCommunityScreenDisplayed() {
       log.info("Checking if Home screen is displayed");
       return waitHelper.isElementPresent(uploadCommunityButton,20);
   }
    
 // ACTION Methods
    // =============================================

   public void clickSelectCommunityButton(String communityType) {
	   communityType = communityType.toUpperCase();
       log.info("Clicking Select Community Button");
       ExtentReportManager.getTest().info("Select Community Button");
       waitHelper.waitForElementClickable(By.xpath("//*[@text='SELECT "+communityType+"']"),10).click();
   }
}

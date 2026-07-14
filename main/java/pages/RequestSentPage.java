package pages;

import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import utils.WaitHelper;

/**
 * EventPage - Page Object for SOS Screen
 *
  */
public class RequestSentPage {

	private AndroidDriver driver;  
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(RequestSentPage.class);
    private By treasurerName = By.xpath("(//*[@text='Enter full name'])[2]");
    
    
  
   public RequestSentPage(AndroidDriver driver) { 
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
       
    }

    // =============================================
    // VERIFICATION
    // =============================================

  
    
 // ACTION Methods
    // =============================================

   
}

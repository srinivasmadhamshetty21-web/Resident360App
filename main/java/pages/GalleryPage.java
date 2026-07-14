package pages;

import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import utils.WaitHelper;

/**
 * EventPage - Page Object for Gallery Screen
 *
  */
public class GalleryPage {

	private AndroidDriver driver;  
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(GalleryPage.class);

    
    
  
   public GalleryPage(AndroidDriver driver) { 
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
       
    }

    // =============================================
    // VERIFICATION
    // =============================================

  
    
 // ACTION Methods
    // =============================================

   
}

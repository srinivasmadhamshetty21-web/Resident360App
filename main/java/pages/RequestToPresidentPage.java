package pages;

import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;

import utils.ExtentReportManager;
import utils.WaitHelper;

/**
 * EventPage - Page Object for Request To President Screen
 *
  */
public class RequestToPresidentPage {

	private AndroidDriver driver;  
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(RequestToPresidentPage.class);

    private By yourRole = By.xpath("//*[contains(@content-desc,'Your Role')]");
    private By tenantValue = By.xpath("//*[@text='Tenant']");
  
    private By nameField = By.xpath("//*[@text='Name']");
    private By phoneNumberField = By.xpath("//*[@text='Phone Number']");
    private By requestToPresidentButton = By.xpath("//*[@text='REQUEST TO PRESIDENT']");
  
  
    
    
  
   public RequestToPresidentPage(AndroidDriver driver) { 
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
       
    }

    // =============================================
    // VERIFICATION
    // =============================================

  
    
 // ACTION Methods
    // =============================================
   public void clickYouRole(String role) {
       log.info("selecting Role");
       ExtentReportManager.getTest().info("electing Role");
       driver.findElement(yourRole).click();
      waitHelper.waitForElementClickable(By.xpath("//*[@text='"+role+"']"),5).click();
       
     }
   
   public void areYouStaying(String staying) {
       log.info("clicking Are you staying");
       ExtentReportManager.getTest().info("clicking Are you staying radio Button");
     // waitHelper.waitForElementClickable(nextButton,5).click();
       driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc='"+staying+"']/android.view.ViewGroup")).click();
     }
   
   public void enterDetails(String name, String phoneNumber) {
       log.info("Entering details");
       ExtentReportManager.getTest().info("clicking Are you staying radio Button");
       waitHelper.waitForElementVisible(nameField,3).sendKeys(name);
       waitHelper.waitForElementVisible(phoneNumberField,3).sendKeys(phoneNumber);
     }
   public void clickResquestToPresident() {
       log.info("Clicking Request To resident Button");
       waitHelper.waitForElementClickable(requestToPresidentButton,3).click();
   }
   public void fillRequestToPresidentDetails(String role,String staying, String phoneNumber, String name) {
       
       ExtentReportManager.getTest().info("Enter Reuqest To OPresident details");
       clickYouRole(role);
       areYouStaying(staying);
       enterDetails(name,phoneNumber);
       clickResquestToPresident();
   }
   
}

package pages;

import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;

import utils.ExtentReportManager;
import utils.WaitHelper;

/**
 * EventPage - Page Object for Management Details Screen
 *
  */
public class ManagementDetailsPage {

	public AndroidDriver driver;  
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(ManagementDetailsPage.class);

    //==========================================
    //Locators
    //===========================================
    private By residentButton = By.xpath("//android.view.ViewGroup[@content-desc='Resident']");
    private By presidentButton = By.xpath("//android.view.ViewGroup[@content-desc='President']");
    private By treasurerButton = By.xpath("//android.view.ViewGroup[@content-desc='Treasurer']");
    private By createCommunity = By.xpath("//*[contains(@text,'Create Community')]");
    
  
  
   public ManagementDetailsPage(AndroidDriver driver) { 
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
       
    }

    // =============================================
    // VERIFICATION
    // =============================================

  
    
 // ACTION Methods
    // =============================================

   public void selectRole(String role) {
       log.info("Selecting Area: " + role);
       ExtentReportManager.getTest().info("Select Area: " + role);
        driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc='"+role+"']")).click();
      }
   public void SelectYourRole(String role) {
       log.info("Clicking on Role");
        driver.findElement( By.xpath("//*[@text='"+role+"']")).click();
        }
   
   public void fillManagementDetails(String role,String presidentName, String treasurerName,String presidentNumber, String treasurerNumber) {
       log.info("Clicking on Role");
      
       SelectYourRole(role);
      switch(role)
      {
      case "Resident":{
    	  ExtentReportManager.getTest().info("Entering President Name: " + presidentName);
    	  ExtentReportManager.getTest().info("Entering President mobile number: " + presidentNumber);
    	  ExtentReportManager.getTest().info("Entering President Name: " + treasurerName);
    	  ExtentReportManager.getTest().info("Entering President mobile number: " + treasurerNumber);
    	  //President details
    	  driver.findElement(By.xpath("(//*[@text='Enter full name'])[1]")).sendKeys(presidentName);
    	 // driver.findElement(By.xpath("(//*[@text='Enter Phone Number'])[1]")).sendKeys(presidentNumber);
    	  waitHelper.waitForElementVisible(By.xpath("(//*[@text='Enter Phone Number'])[1]"),3).sendKeys(presidentNumber);
    	//Treasurer details
    	  driver.findElement(By.xpath("(//*[@text='Enter full name'])[2]")).sendKeys(treasurerName);
    	  //driver.findElement(By.xpath("(//*[@text='Enter Phone Number'])[2]")).sendKeys(treasurerNumber);
    	  waitHelper.waitForElementVisible(By.xpath("(//*[@text='Enter Phone Number'])[2]"),3).sendKeys(treasurerNumber);
    	  
    	  break;
      		}
    	 
      case "President":{
    	  
    	  ExtentReportManager.getTest().info("Entering President Name: " + treasurerName);
    	  ExtentReportManager.getTest().info("Entering President mobile number: " + treasurerNumber);
    	//Treasurer details
    	  driver.findElement(By.xpath("(//*[@text='Enter full name'])[1]")).sendKeys(treasurerName);
    	  driver.findElement(By.xpath("(//*[@text='Enter Phone Number'])[1]")).sendKeys(treasurerNumber);
    	  break;
      		}
      case "Treasurer":{
	 	  ExtentReportManager.getTest().info("Entering President Name: " + presidentName);
    	  ExtentReportManager.getTest().info("Entering President mobile number: " + presidentNumber);
    	  //President details
    	  driver.findElement(By.xpath("(//*[@text='Enter full name'])[1]")).sendKeys(presidentName);
    	  driver.findElement(By.xpath("(//*[@text='Enter Phone Number'])[1]")).sendKeys(presidentNumber);
    	  break;
	  	}
	  default:{
		 break;}
      }
      //driver.findElement(createCommunity).click();
      waitHelper.waitForElementClickable(createCommunity,5).click();
      }
   
}

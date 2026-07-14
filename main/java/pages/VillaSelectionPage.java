package pages;

import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;

import utils.ExtentReportManager;
import utils.WaitHelper;

/**
 * EventPage - Page Object for SOS Screen
 *
  */
public class VillaSelectionPage {

	private AndroidDriver driver;  
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(VillaSelectionPage.class);

    private By appartmentOrVillaSelection = By.xpath("//*[@content-desc='1']");
    private By flatType = By.xpath("//*[@text='Select Flat Type']");
    private By selectFlat = By.xpath("//*[@text='2BHK']");
    private By yourRoleDopdown = By.xpath("//*[contains(@content-desc,'Your Role')]");
    private By nameField = By.xpath("//*[@text='Name']");
    private By phoneNumberField = By.xpath("//*[@text='Phone Number']");
    private By requestToPresidentbutton = By.xpath("//*[@content-desc='REQUEST TO PRESIDENT']");
	
   
  
   public VillaSelectionPage(AndroidDriver driver) { 
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
       
    }

    // =============================================
    // VERIFICATION
    // =============================================
   public boolean isVillaSelectionScreenDisplayed() {
       log.info("Checking if Community Selection screen is displayed");
       return waitHelper.isElementPresent(flatType,20);
   }
  
  
 // ACTION Methods
    // =============================================

   public void clickVillaOrFlatFlatNumber(String villaOrFlatNo) {
       ExtentReportManager.getTest().info("clicking FlatType");
       waitHelper.waitForElementVisible(By.xpath("//*[@content-desc='"+villaOrFlatNo+"']"),3).click();
     }
   public void selectFlatType() {
       ExtentReportManager.getTest().info("clicking FlatType");
       waitHelper.waitForElementVisible(flatType,3).click();
     }
   public void clickFlatType(String flatType) {
       log.info("Clicking Flat Type");
       waitHelper.waitForElementClickable(By.xpath("//*[@text='"+flatType+"']"),5).click();
   }
   public void clickyourRoleDropdown() {
       log.info("Clicking Your Role Dropdown Type");
       waitHelper.waitForElementClickable(yourRoleDopdown,5).click();
   }
   
   public void selectRole(String role) {
       ExtentReportManager.getTest().info("Selecting Role");
       waitHelper.waitForElementVisible(By.xpath("//*[@content-desc='"+role+"']"),3).click();
     }
   public void clickAreYouStayingThisFlat(String staying) {
       log.info("Clicking Are you Staying this Flat");
       waitHelper.waitForElementClickable(By.xpath("//*[@content-desc='"+staying+"']"),5).click();
   }
   
   public void enterNameField(String name) {
       log.info("Entering Name: " + name);
       ExtentReportManager.getTest().info("Enter Name: " + name);
       waitHelper.waitForElementVisible(nameField,3).clear();
       driver.findElement(nameField).sendKeys(name);
   }
   public void enterPhoneNumberField(String phoneNumber) {
       log.info("Entering Phone Number: " + phoneNumber);
       ExtentReportManager.getTest().info("Enter Phone Number: " + phoneNumber);
       waitHelper.waitForElementVisible(phoneNumberField,3).clear();
       driver.findElement(phoneNumberField).sendKeys(phoneNumber);
   }
   
   public void clickRequestToPresidentButton() {
       log.info("Clicking Request To President");
       waitHelper.waitForElementClickable(requestToPresidentbutton,5).click();
   }
   
   public void fillFlatSelectionPage(String VillaOrFlatNo,String CommunityType,String flatType,String role,String staying,String name,String phoneNumber) {
	  
	   clickVillaOrFlatFlatNumber(VillaOrFlatNo);
	   if(CommunityType=="Flat") {
		   selectFlatType();
		   clickFlatType(flatType);
	   }
	   clickyourRoleDropdown();
	   selectRole(role);
	   if(role=="Owner")
	   {
		   clickAreYouStayingThisFlat(staying);
	   }
	   enterNameField(name);
	   enterPhoneNumberField(phoneNumber);
	   clickRequestToPresidentButton();
   }
}

package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import java.util.NoSuchElementException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import utils.ExtentReportManager;
import utils.WaitHelper;

/**
 * EventPage - Page Object for Community Screen
 *
  */
public class CreateCommunityPage {

	public AndroidDriver driver;  
    private WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(CreateCommunityPage.class);

    //==========================================
    //Locators
    //===========================================
    
   // private By addCommunity = By.xpath("//*[@content-desc='Community']");
    
   private By communityName = By.xpath("//*[contains(@text,'Community Name*')]");
    //private By communityName = By.xpath("//*[contains(@text,'Enter pincode first')]");
    
    private By selectCommunityType = By.xpath("//*[contains(@content-desc,'Community')]");
    
    private By createCommunityButton = By.xpath("//*[@text='CREATE COMMUNITY']");
    
    private By pincode = By.xpath("//*[@text='Pincode*']");
    
    private By selectArea = By.xpath("//*[@text='Select Area*']");
    
   // private By selectAreaDropdown = By.xpath("//*[@text='']");
    private By selectValue = By.xpath("//*[@content-desc='Hafeezpet']");
    
    private By city = By.xpath("//*[@text='City*']");
    
    private By state = By.xpath("//*[@text='State']");
    
    private By communityAddress = By.xpath("//*[@text='Community Address*']");
    
    private By apartment = By.xpath("//*[@content-desc='Apartment']");
    
    private By villas = By.xpath("//*[@content-desc='Villas']");
    
    private By nextButton = By.xpath("//*[@content-desc='NEXT']");
    
    //private By structureInfo = By.xpath("//*[@text=No. of Blocks*']");
    
    private By blockAVillas = By.xpath("(//*[@text='No. of Villas*'])[1]");
    
    private By blockBVillas = By.xpath("(//*[@text='No. of Villas*'])[2]");
    
    private By blockCVillas = By.xpath("(//*[@text='No. of Villas*'])[3]");
    
    private By blockDVillas = By.xpath("(//*[@text='No. of Villas*'])[4]");
    
    private By blockEVillas = By.xpath("(//*[@text='No. of Villas*'])[5]");
    
    private By selectRole = By.xpath("//*[contains(@content-desc,'Select Role')]");
    
   // private By presidentName = By.xpath("//*[@text='President Name']");
    private By presidentName = By.xpath("(//*[@text='Enter full name'])[1]");
    private By presidentPhone = By.xpath("(//*[@text='Enter Phone Number'])[1]");
    private By treasurerName = By.xpath("(//*[@text='Enter full name'])[2]");
     
    private By treasurerPhone = By.xpath("(//*[@text='Enter Phone Number'])[2]");
    
   // private By treasurerName = By.xpath("//*[@text='Treasurer Name']");
    
    private By presidentSendRequest = By.xpath("(//*[@text='SEND REQUEST'])[1]");
    
    private By treasurerSendRequest = By.xpath("(//*[@text='SEND REQUEST'])[2]");
    
  //  private By createButton = By.xpath("//*[@content-desc='CREATE']");
    
    private By structureInfo = By.xpath("//*[@text='No. of Blocks']");
    //Create Villa Page
    private By noOfVillasABlock = By.xpath("(//*[@text='No. of Villas*'])[1]");
    private By noOfVillasBBlock = By.xpath("(//*[@text='No. of Villas*'])[2]");
    private By blockAVilla1 = By.xpath("//android.view.ViewGroup[2]/android.widget.ScrollView/android.view.ViewGroup/android.widget.ImageView[1]");
  //  private By blockAVilla2 = By.xpath("//android.view.ViewGroup[2]/android.widget.ScrollView/android.view.ViewGroup/android.widget.ImageView[2]");
  
    //private By blockAVilla2 = By.xpath("//android.view.ViewGroup[2]/android.widget.ScrollView/android.view.ViewGroup/android.widget.ImageView[2]");
    private By blockAVillaexpansion = By.xpath("(//*[@text=''])[1]");
    private By blockBVillaexpansion = By.xpath("(//*[@text=''])[2]");
    private By yourRole = By.xpath("//*[contains(@content-desc,'Select Role')]");
    
    private By presidentName1 = By.xpath("//*[@text='President Name']");
    private By treasurerName1 = By.xpath("//*[@text='Treasurer Name']");
    private By presidentPhoneNumber = By.xpath("(//*[@text='Phone Number'])[1]");
    private By treasurerPhoneNumber = By.xpath("(//*[@text='Phone Number'])[2]");
    private By createButton = By.xpath("//*[@content-desc='CREATE']");
    
    private By ClickContinueButton = By.xpath("//*[@text='CONTINUE']");
  
    private By addBlocksRadionButton = By.xpath("//*[contains(@content-desc,'Add Blocks')]");
    private By addBlocksButton = By.xpath("//*[@text='ADD BLOCKS']");
    private By addApartmentsButton = By.xpath("//*[@text='ADD APARTMENTS']");
    private By addBlocksCount = By.xpath("//*[@text='0']");
    private By addApartmentsCount = By.xpath("(//*[@text='+'])[2]");
    
    private By startVillasFrom = By.xpath("//*[@text='Start Villas From']");
    private By endingVillasTo = By.xpath("//*[@text='Ending Villas To']");
	
  //android.widget.EditText[@text="Start Villas From"]
    
   // private By addApartmentsCount1 = By.xpath("(//*[@text='+'])[1]");
    //private By addApartmentsCount2 = By.xpath("(//*[@text='+'])[2]");
    
    private By addApartmentsCount1 = By.xpath("(//*[@text='0'])[1]");
    private By addApartmentsCount2 = By.xpath("(//*[@text='0'])[2]");
     
    private By enteredcommunityName = By.xpath("//*[@text='Tedtgfs']");
    
    private By blockATotalFlats = By.xpath("(//*[@text='Total Flats*'])[1]");
    private By blockBTotalFlats = By.xpath("(//*[@text='Total Flats*'])[2]");
    
    private By blockATotalFloors = By.xpath("(//*[@text='Total Floors*'])[1]");
    private By blockBTotalFloors = By.xpath("(//*[@text='Total Floors*'])[2]");
    private By noOfApartmentsABlock = By.xpath("(//android.widget.TextView[@text='+'])[1]");
    private By noOfApartmentsBBlock = By.xpath("(//android.widget.TextView[@text='+'])[2]");
    private By startFlat = By.xpath("(//*[@text=\"Start Flat\"])[1]");
    private By endFlat = By.xpath("(//*[@text=\"End Flat\"])[1]");
    
    private By selectYourRole = By.xpath("//android.widget.TextView[@text='Treasurer']");
    public By nextButton1 = By.xpath("//*[@text='NEXT']");
    
   public CreateCommunityPage(AndroidDriver driver) { 
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
       
    }

    // =============================================
    // VERIFICATION
    // =============================================

  
    
 // ACTION Methods
    // =============================================

   public void enterpinCode(String pinCode) {
       log.info("Entering pinCode: " + pinCode);
       ExtentReportManager.getTest().info("Entered Pincode: " + pinCode);
       waitHelper.waitForElementVisible(pincode,5).clear();
       driver.findElement(pincode).sendKeys(pinCode);
   }
   
   public void selectArea(String Area) {
       log.info("Selecting Area: " + Area);
       ExtentReportManager.getTest().info("Select Area: " + Area);
      // waitHelper.waitForElementVisible(selectArea,3).clear();
       //waitHelper.waitForElementVisible(By.xpath("//*[@content-desc='"+Area+"']"),3).clear();
       driver.findElement(selectArea).click();
       waitHelper.waitForElementVisible(By.xpath("//*[@content-desc="+"'"+Area+"'"+"]"),3);
      driver.findElement(By.xpath("//*[@content-desc='"+Area+"']")).click();
     //  driver.findElement(selectValue).click();
   }
   public void entercommunityAddress(String address) {
       log.info("Entering address: " + address);
       ExtentReportManager.getTest().info("Enter community Address: " + address);
       waitHelper.waitForElementVisible(communityAddress,3).clear();
       driver.findElement(communityAddress).sendKeys(address);
   }
   public void clickCommunityType(String communityType) {
       log.info("Clicking CoomunityType");
       waitHelper.waitForElementClickable(By.xpath("//*[contains(@content-desc,"+"'"+communityType+"'"+")]"),5).click();
   }
  
   public void clickNextButton1() {
       log.info("Clicking Next Button");
       ExtentReportManager.getTest().info("Clicking Next Button");
      // driver.findElement(nextButton).click();
       waitHelper.waitForElementClickable(nextButton1,3).click();
     }
   public void clickNextButton() {
       log.info("Clicking Next Button");
       ExtentReportManager.getTest().info("Clicking Next Button");
      // driver.findElement(nextButton).click();
       waitHelper.waitForElementClickable(nextButton,3).click();
     }
   public void clickCreateCommunityButton() {
       log.info("Clicking Create Community Button");
       ExtentReportManager.getTest().info("Clicking Create Community Button");
       driver.findElement(createCommunityButton).click();
       
     }
   
    
   public void enterCommunityName(String name) {
       log.info("Entering Community Name: " + name);
       ExtentReportManager.getTest().info("Entered Community Name: " + name);
       waitHelper.waitForElementVisible(communityName,5).clear();
       driver.findElement(communityName).sendKeys(name);
   }
   
   public void enterNewCommunityName(String existingName,String newName) {
       log.info("Entering Community Name: " + newName);
       ExtentReportManager.getTest().info("Changed from "+existingName+" to "+ newName);
       //waitHelper.waitForElementVisible(communityName,3).clear();
       driver.findElement(By.xpath("//*[@text="+"'"+existingName+"'"+"]")).sendKeys(newName);
   }
   public void enterStructureInfo(int blocks) {
       log.info("Entering blocks Info: " + blocks);
       ExtentReportManager.getTest().info("Enter Structure Info: " + blocks);
       waitHelper.waitForElementVisible(structureInfo,3).clear();
       //driver.findElement(structureInfo).sendKeys(blocks);
   }
   public void clickContinueButton() {
       log.info("Click Continue Button");
       ExtentReportManager.getTest().info("Click Continue Button");
       waitHelper.waitForElementClickable(ClickContinueButton,5).click();
   }
   
   public void fillSelectCommunityType(String communityType) {
       log.info("Entering communiy Type: " + communityType);
       ExtentReportManager.getTest().info("Enter community Name: " + communityType);
       clickCommunityType(communityType);
     // clickContinueButton();
   }
   
   public void fillFindYourCommunity(String name,String pinCode) {
       log.info("Entering communiy Type: " + name);
       ExtentReportManager.getTest().info("Enter community Name: " + name);
       enterpinCode(pinCode);
       waitHelper.waitForElementVisible(communityName,5).clear();
       enterCommunityName(name);
       clickCreateCommunityButton();
   }
   
   public void selectStructureBuilder(String blocks) {
       log.info("Select Add Blocks: " + blocks);
       ExtentReportManager.getTest().info("Select Add Blocks: " + blocks);
       waitHelper.waitForElementClickable(By.xpath("//*[contains(@content-desc,"+"'"+blocks+"'"+")]"),5).click();
   }
   
   public void clickAddBlocksButton() {
       log.info("Click Add Blocks Button");
       ExtentReportManager.getTest().info("Click Add Blocks Button");
       waitHelper.waitForElementClickable(addBlocksButton,5).click();
   }
    
   public void clickAddAprtmentsButton() {
       log.info("Click Add Blocks Button");
       ExtentReportManager.getTest().info("Click Add Appartments Button");
       waitHelper.waitForElementClickable(addApartmentsButton,3).click();
   }
   public void addingBlocks(String blocksCount) {
       log.info("Adding Blocks ");
       ExtentReportManager.getTest().info("Adding Blocks: "+blocksCount);
       driver.findElement(addBlocksCount).sendKeys(blocksCount);
 }
   
   public void addingApartemnts(String blocksCount, String blockAApartCnt, String blockBAprtCnt) {
       log.info("Adding Apartments ");
       ExtentReportManager.getTest().info("Adding Apartments BlockA count:"+blockAApartCnt);
       ExtentReportManager.getTest().info("Adding Apartments BlockB count:"+blockBAprtCnt);
      /* for(int blkCnt =1 ; blkCnt<=Integer.parseInt(blocksCount);blkCnt++)
       {
    	   for(int blockACnt =1; blockACnt<=Integer.parseInt(blockAApartCnt);blockACnt++)
    		{
    		   driver.findElement(By.xpath("(//*[@text='+'])["+blockAApartCnt+"]")).click();
    		}
    	   for(int blockBCnt =1; blockBCnt<=Integer.parseInt(blockAApartCnt);blockBCnt++)
			{
			   driver.findElement(By.xpath("(//*[@text='+'])["+blockBAprtCnt+"]")).click();
			}
       }*/
   //   driver.findElement(addApartmentsCount1).sendKeys(blockAApartCnt);
      //driver.findElement(addApartmentsCount2).sendKeys(blockBAprtCnt);
       waitHelper.waitForElementClickable(noOfApartmentsABlock,3).click();
      driver.findElement(noOfApartmentsABlock).click();
      waitHelper.waitForElementClickable(noOfApartmentsBBlock,3).click();
      driver.findElement(noOfApartmentsBBlock).click();
     
      clickContinueButton();
   }
     
   public void enterTotalFlats(String blocknumber, String totalFlats) {
       log.info("Entering Total Flats: " + totalFlats);
       ExtentReportManager.getTest().info("Entering Total Flats: " + totalFlats);
       waitHelper.waitForElementClickable(blockATotalFlats, 3).clear();
       driver.findElement(By.xpath("(//*[@text='Total Flats*'])["+blocknumber+"]")).sendKeys(totalFlats);
   }
   public void enterTotalFloors(String blocknumber, String totalFloors) {
       log.info("Entering Total Floors: " + totalFloors);
       ExtentReportManager.getTest().info("Entering Total Floors: " + totalFloors);
       waitHelper.waitForElementClickable(blockBTotalFloors, 3).clear();
       driver.findElement(By.xpath("(//*[@text='Total Floors*'])["+blocknumber+"]")).sendKeys(totalFloors);
   }
   public void enterStartFlat(String startFlatNumber, String number) {
       log.info("Entering Start Flat Number: " + startFlatNumber);
       //waitHelper.waitForElementVisible(communityName,3).clear();
       driver.findElement(By.xpath("(//*[@text='Start Flat'])["+startFlatNumber+"]")).sendKeys(number);
   }
   public void enterEndFlat(String endFlatNumber, String number) {
       log.info("Entering Start Flat Number: " + endFlatNumber);
       //waitHelper.waitForElementVisible(communityName,3).clear();
       driver.findElement(By.xpath("(//*[@text='End Flat'])["+endFlatNumber+"]")).sendKeys(number);
   }
   
   
   // need to update for villas
   public void addNumberOfVillas(String startVillaFrom, String endVillasTo) {
       log.info("Adding Apartments ");
           
      driver.findElement(startVillasFrom).sendKeys(startVillaFrom);
      driver.findElement(endingVillasTo).sendKeys(endVillasTo);
     
      clickNextButton();
   }
   
  
   //Data filling methods 
   public void fillCommunityInformation(String pinCode,String  Area,String Address, String existingName, String Name)
   {
	  // enterpinCode(pinCode);
	   selectArea(Area);
	   entercommunityAddress(Address);
	   enterNewCommunityName(existingName,Name);
	 //  clickCommunityType(communityType);
	 //  clickNextButton();
	   //enterStructureInfo(2);
	   //clickNextButton();
	   //driver.findElement(noOfVillasABlock).sendKeys(2);
	   //driver.findElement(noOfVillasABlock).sendKeys(2);
	   clickContinueButton();
	   
   }
	public void fillStructureBuilder(String blocks)
	{
		//selectStructureBuilder(blocks);
		clickAddBlocksButton();
	}
	public void fillBlocksInfo(String blocks,String blocksCnt)
	{
		fillStructureBuilder(blocks);
		//addingBlocks(blocksCnt);
		clickContinueButton();
		
	}
	
	public void fillApartmentInfo(String blocksCount, String blockAApartCnt, String blockBAprtCnt)
	{
		addingApartemnts(blocksCount,blockAApartCnt,blockBAprtCnt);
		clickContinueButton();
		
	}
	public void fillAddFlatsAndFloors(String blockNumber,String totalFlats, String totalFloors)
	{
		enterTotalFloors("1","1");
		enterTotalFloors("2","1");
		//enterTotalFlats("1","1");
		//enterTotalFlats("2","1");
		enterStartFlat("1", "1");
		enterEndFlat("1","1");
		//enterStartFlat("2", "1");
		//enterEndFlat("2","1");
		clickContinueButton();
		clickNextButton();
	}
	
}

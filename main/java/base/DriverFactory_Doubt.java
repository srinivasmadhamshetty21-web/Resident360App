package base;

import java.net.MalformedURLException;
import java.net.URL;
import java.sql.DriverManager;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.chrome.ChromeDriver;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import utils.WaitHelper;

public class DriverFactory_Doubt {
	
	public static AndroidDriver driver; 
    protected static WaitHelper waitHelper;
    protected static final Logger log = LogManager.getLogger(BaseTest_doubt.class);
	 public static void initializeDriver(String platform)
	            throws MalformedURLException {

	        switch (platform.toLowerCase()) {

	            case "web":
	             //   DriverManager.getDriver(new ChromeDriver());
	                
	                break;

	            case "android":
	            	UiAutomator2Options options = new UiAutomator2Options();
	            	options.setPlatformName(ConfigReader.getPlatformName());
	                options.setAutomationName(ConfigReader.getAutomationName());
	                options.setDeviceName(ConfigReader.getDeviceName());
	                options.setUdid(ConfigReader.getUDID());
	                options.setPlatformVersion(ConfigReader.getPlatformVersion());

	                // App details
	                options.setAppPackage(ConfigReader.getAppPackage());
	                options.setAppActivity(ConfigReader.getAppActivity());

	                // Special fix for Realme/OPPO Android 10 permission issue
	                // This was discovered during setup of RMX2030 device
	                options.setCapability("appium:ignoreHiddenApiPolicyError",
	                        ConfigReader.getIgnoreHiddenApiPolicyError());

	                // noReset=true means app data is NOT cleared before each test class
	                // Change to false if you want fresh app state every run
	                options.setNoReset(ConfigReader.getNoReset());

	                // Auto accept permission popups (camera, location etc)
	                options.setAutoGrantPermissions(true);

	                // Initialize driver
	                  driver = new AndroidDriver(new URL(ConfigReader.getAppiumServerURL()), options);
	                
	                // Set implicit wait
	                driver.manage().timeouts().implicitlyWait(
	                        Duration.ofSeconds(ConfigReader.getImplicitWait()));

	                // Initialize WaitHelper - available to all test classes
	                waitHelper = new WaitHelper(driver);

	                log.info("========== Driver Started Successfully ==========");
	                break;

	            case "ios":
	                XCUITestOptions iosOptions =
	                        new XCUITestOptions()
	                                .setDeviceName("iPhone 15");

	              /*  DriverManager.getDriver(
	                        new IOSDriver(
	                                new URL("http://127.0.0.1:4723"),
	                                iosOptions));*/
	                break;
	        }
	    }
}

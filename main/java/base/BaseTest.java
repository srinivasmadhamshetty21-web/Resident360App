package base;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.WaitHelper;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * BaseTest - Parent class for ALL test classes
 * Every test class must extend this class
 *
 * This class:
 * - Starts the Appium driver before tests run (@BeforeClass)
 * - Stops the driver after tests finish (@AfterClass)
 * - Provides driver and waitHelper to all test classes
 */
public class BaseTest {

	
    // Available to all test classes that extend BaseTest
    //protected AndroidDriver driver;  
	public AndroidDriver driver; 
    protected WaitHelper waitHelper;
    protected static final Logger log = LogManager.getLogger(BaseTest.class);

   
    @BeforeClass
    public void startDriver() throws MalformedURLException {
        log.info("========== Starting Driver ==========");
        log.info("Device: " + ConfigReader.getDeviceName());
        log.info("UDID: " + ConfigReader.getUDID());
        log.info("App: " + ConfigReader.getAppPackage());

        UiAutomator2Options options = new UiAutomator2Options();

        // Device details - all from config.properties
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

        // Running Appium server
    /*   AppiumDriverLocalService service = new AppiumServiceBuilder()
                .usingPort(4723)
                .build();

        service.start();

        if (service.isRunning()) {
            System.out.println("Appium Server Started Successfully");
        }*/
        // Initialize driver
      //  driver = new AndroidDriver(new URL(ConfigReader.getAppiumServerURL()), options);
        driver = new AndroidDriver(new URL(ConfigReader.getAppiumServerURL()), options);
        
        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getImplicitWait()));

        // Initialize WaitHelper - available to all test classes
        waitHelper = new WaitHelper(driver);

        log.info("========== Driver Started Successfully ==========");
    }

    @AfterClass
    public void stopDriver() {
        if (driver != null) {
            driver.quit();
            log.info("========== Driver Stopped ==========");
        }
    }
}

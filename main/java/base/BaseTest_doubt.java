package base;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.beust.jcommander.Parameters;

import utils.WaitHelper;

import java.net.MalformedURLException;
import java.net.URL;
import java.sql.DriverManager;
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
public class BaseTest_doubt extends DriverFactory_Doubt{

    @BeforeMethod
  //  @Parameters("platform")
    public void setup(String platform)
            throws Exception {

        DriverFactory_Doubt.initializeDriver(ConfigReader.getPlatform());
    }

    @AfterMethod
    public void tearDown() {
        //DriverManager.quitDriver();
    }
}
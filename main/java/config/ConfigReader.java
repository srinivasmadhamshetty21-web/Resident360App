package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - Reads all values from config.properties
 * Always read from config.properties through this class
 */

public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_PATH = "src/test/resources/config.properties";

    static {
        try {
            FileInputStream fis = new FileInputStream(CONFIG_PATH);
            properties = new Properties();
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            throw new RuntimeException("ERROR: config.properties not found at: " + CONFIG_PATH);
        }
    }

    // Device
    public static String getDeviceName()        { return properties.getProperty("deviceName"); }
    public static String getUDID()              { return properties.getProperty("udid"); }
    public static String getPlatformName()      { return properties.getProperty("platformName"); }
    public static String getPlatformVersion()   { return properties.getProperty("platformVersion"); }
    public static String getAutomationName()    { return properties.getProperty("automationName"); }

    // App
    public static String getAppPackage()        { return properties.getProperty("appPackage"); }
    public static String getAppActivity()       { return properties.getProperty("appActivity"); }
    public static String getDriver()       { return properties.getProperty("driver"); }
    public static String getPlatform()       { return properties.getProperty("platform"); }
    

    // Server
    public static String getAppiumServerURL()   { return properties.getProperty("appiumServerURL"); }

    //Login Test Data
    public static String getValidMobileNumber() { return properties.getProperty("validMobileNumber"); }
    public static String getValidOTP()          { return properties.getProperty("validOTP"); }
    public static String getInvalidMobileNumber(){ return properties.getProperty("invalidMobileNumber"); }
    public static String getInvalidOTP()        { return properties.getProperty("invalidOTP"); }
    public static String getAlreadyRegisteredNumber() { return properties.getProperty("alreadyRegisteredNumber");}
    
 // Registration test data
    //public static String getValidName()            { return properties.getProperty("validName"); }
    //public static String getValidEmail()           { return properties.getProperty("validEmail"); }
    public static String getInvalidEmail()         { return properties.getProperty("invalidEmail"); }
    public static String getValidMPIN()            { return properties.getProperty("validMPIN"); }
    public static String getInvalidMPIN()          { return properties.getProperty("invalidMPIN"); }
    public static String getPinCode()          { return properties.getProperty("pinCode"); }
    public static String getArea()          { return properties.getProperty("area"); }
    public static String getCommunityAddress()          { return properties.getProperty("communityAddress"); }
    public static String getCommunityType()          { return properties.getProperty("communityType"); }


    // Timeouts
    public static int getImplicitWait()         { return Integer.parseInt(properties.getProperty("implicitWait")); }
    public static int getExplicitWait()         { return Integer.parseInt(properties.getProperty("explicitWait")); }

    // Appium flags
    public static boolean getIgnoreHiddenApiPolicyError() {
        return Boolean.parseBoolean(properties.getProperty("ignoreHiddenApiPolicyError"));
    }
    public static boolean getNoReset() {
        return Boolean.parseBoolean(properties.getProperty("noReset"));
    }
    
    
}

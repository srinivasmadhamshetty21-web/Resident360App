package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.ConfigReader;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ExtentReportManager - Generates HTML test report after every run
 * After tests finish, open reports/ExtentReport_TIMESTAMP.html in browser
 */
public class ExtentReportManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentReports getInstance() {
        if (extent == null) {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String reportPath = "reports/ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("Resident User - Test Report");
            spark.config().setReportName("Mobile Automation Results");
            spark.config().setTimeStampFormat("dd-MM-yyyy HH:mm:ss");

            extent = new ExtentReports();
            extent.attachReporter(spark);
         /* extent.setSystemInfo("App", "com.aptapace.Resident_User");
            extent.setSystemInfo("Device", "RMX2030");
            extent.setSystemInfo("Android", "10");*/
            extent.setSystemInfo("App", ConfigReader.getAppPackage());
            extent.setSystemInfo("Device", ConfigReader.getDeviceName());
            extent.setSystemInfo("Android", ConfigReader.getPlatformVersion());
            extent.setSystemInfo("Tester", "QA");
        }
        return extent;
    }

    public static ExtentTest getTest()                      { return test.get(); }
    public static void setTest(ExtentTest extentTest)       { test.set(extentTest); }
    public static void flushReports()                       {
        if (extent != null) extent.flush();
    }
}

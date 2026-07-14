package utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestListener - Automatically handles pass/fail/skip events
 * - Creates report entry for each test
 * - Takes screenshot automatically on failure
 * - Registered in testng.xml so no manual setup needed
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = ExtentReportManager.getInstance()
                .createTest(result.getMethod().getMethodName(),
                        result.getMethod().getDescription());
        ExtentReportManager.setTest(extentTest);
        ExtentReportManager.getTest().info("Test Started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.getTest().log(Status.PASS, "PASSED");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentReportManager.getTest().log(Status.FAIL, "FAILED");
        ExtentReportManager.getTest().log(Status.FAIL, result.getThrowable());

        // Auto screenshot on failure
        try {
            Object instance = result.getInstance();
            AndroidDriver driver = (AndroidDriver) instance.getClass()
                    .getField("driver").get(instance);

            String path = ScreenshotHelper.takeScreenshot(driver,
                    result.getMethod().getMethodName());

            if (path != null) {
                ExtentReportManager.getTest()
                        .addScreenCaptureFromPath("../../" + path, "Failure Screenshot");		
            }
        } catch (Exception e) {
            ExtentReportManager.getTest()
                    .log(Status.WARNING, "Could not capture screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.getTest().log(Status.SKIP, "SKIPPED");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flushReports();
    }
}

package utils;

import io.appium.java_client.android.AndroidDriver;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotHelper - Takes screenshots automatically on test failure
 * Called by TestListener - you don't need to call this manually
 */
public class ScreenshotHelper {

    private static final Logger log = LogManager.getLogger(ScreenshotHelper.class);
    private static final String SCREENSHOT_DIR = "reports/screenshots/";

    public static String takeScreenshot(AndroidDriver driver, String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = testName + "_FAILED_" + timestamp + ".png";
        String fullPath = SCREENSHOT_DIR + fileName;

        try {
            new File(SCREENSHOT_DIR).mkdirs();
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(fullPath));
            log.info("Screenshot saved: " + fullPath);
            return fullPath;
        } catch (IOException e) {
            log.error("Screenshot failed: " + e.getMessage());
            return null;
        }
    }
}

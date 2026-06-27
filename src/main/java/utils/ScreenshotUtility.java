package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtility {

    public static String captureScreenshot(WebDriver driver, String testName) {

        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        String screenshotPath = "screenshots/" + testName + "_" + timeStamp + ".png";

        File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        File destinationFile = new File(screenshotPath);

        // Create screenshots folder if it doesn't exist
        destinationFile.getParentFile().mkdirs();

        try {

            FileUtils.copyFile(sourceFile, destinationFile);

            System.out.println("Screenshot Saved : " + screenshotPath);

        } catch (IOException e) {

            e.printStackTrace();

        }

        return screenshotPath;
    }

}
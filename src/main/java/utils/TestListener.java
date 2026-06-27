package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentReportManager.getReportInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {

        System.out.println("===== Test Execution Started =====");

    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());

        test.set(extentTest);

    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test Passed Successfully");

    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.get().fail(result.getThrowable());

        try {

            // Get WebDriver from BaseTest
            WebDriver driver = (WebDriver) result.getTestClass()
                    .getRealClass()
                    .getSuperclass()
                    .getDeclaredField("driver")
                    .get(result.getInstance());

            // Capture Screenshot
            String screenshotPath = ScreenshotUtility.captureScreenshot(
                    driver,
                    result.getMethod().getMethodName());

            // Attach Screenshot in Extent Report
            test.get().fail(
                    "Screenshot",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.get().skip("Test Skipped");

    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();

        System.out.println("===== Test Execution Completed =====");

    }

}
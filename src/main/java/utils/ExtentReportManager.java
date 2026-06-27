package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getReportInstance() {

        if (extent == null) {

            // Report Location
            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter("reports/ExtentReport.html");

            // Report Configuration
            sparkReporter.config().setDocumentTitle("SauceDemo Automation Report");
            sparkReporter.config().setReportName("QA Automation Execution Report");

            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            // System Information
            extent.setSystemInfo("Project", "SauceDemo");
            extent.setSystemInfo("Tester", "Kalpesh Mali");
            extent.setSystemInfo("Automation Tool", "Selenium");
            extent.setSystemInfo("Language", "Java");
            extent.setSystemInfo("Framework", "TestNG");
            extent.setSystemInfo("IDE", "IntelliJ IDEA");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", "Chrome");

        }

        return extent;
    }

}
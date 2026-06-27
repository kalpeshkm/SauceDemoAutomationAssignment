package tests;

import config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.DriverFactory;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        // Initialize Browser
        driver = DriverFactory.initializeDriver();

        // Maximize Browser
        driver.manage().window().maximize();

        // Open Application URL
        driver.get(ConfigReader.getProperty("url"));

        System.out.println("====================================");
        System.out.println("Application Launched Successfully");
        System.out.println("URL : " + ConfigReader.getProperty("url"));
        System.out.println("Browser : " + ConfigReader.getProperty("browser"));
        System.out.println("====================================");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {

            DriverFactory.quitDriver();

            System.out.println("====================================");
            System.out.println("Browser Closed Successfully");
            System.out.println("====================================");
        }
    }

    // Return Driver
    public WebDriver getDriver() {

        return driver;
    }
}
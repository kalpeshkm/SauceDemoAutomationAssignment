package utils;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class DriverFactory {

    private static WebDriver driver;

    // Initialize Driver
    public static WebDriver initializeDriver() {

        if (driver == null) {

            String browser = ConfigReader.getProperty("browser");

            if (browser.equalsIgnoreCase("chrome")) {

                WebDriverManager.chromedriver().setup();

                ChromeOptions options = new ChromeOptions();

                driver = new ChromeDriver(options);

            } else {

                throw new RuntimeException("Browser Not Supported : " + browser);

            }

            // Maximize Browser
            driver.manage().window().maximize();

            // Delete Cookies
            driver.manage().deleteAllCookies();

            // Implicit Wait
            driver.manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(
                            Long.parseLong(ConfigReader.getProperty("implicitWait"))));

            // Page Load Timeout
            driver.manage().timeouts().pageLoadTimeout(
                    Duration.ofSeconds(
                            Long.parseLong(ConfigReader.getProperty("pageLoadTimeout"))));

        }

        return driver;
    }

    // Get Driver
    public static WebDriver getDriver() {
        return driver;
    }

    // Close Browser
    public static void quitDriver() {

        if (driver != null) {

            driver.quit();

            driver = null;

        }

    }

}
package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtility {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public WaitUtility(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    // Wait until element is visible
    public WebElement waitForElementVisible(WebElement element) {

        return wait.until(ExpectedConditions.visibilityOf(element));

    }

    // Wait until element is clickable
    public WebElement waitForElementClickable(WebElement element) {

        return wait.until(ExpectedConditions.elementToBeClickable(element));

    }

    // Wait until element is invisible
    public boolean waitForElementInvisible(WebElement element) {

        return wait.until(ExpectedConditions.invisibilityOf(element));

    }

    // Wait until title contains text
    public boolean waitForTitleContains(String title) {

        return wait.until(ExpectedConditions.titleContains(title));

    }

    // Wait until URL contains text
    public boolean waitForUrlContains(String url) {

        return wait.until(ExpectedConditions.urlContains(url));

    }

    // Wait until alert is present
    public void waitForAlert() {

        wait.until(ExpectedConditions.alertIsPresent());

    }

}
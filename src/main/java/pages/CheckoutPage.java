package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtility;

public class CheckoutPage {

    WebDriver driver;
    WaitUtility wait;

    // Constructor
    public CheckoutPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WaitUtility(driver);

        PageFactory.initElements(driver, this);
    }

    // ==================================
    // Checkout Information Locators
    // ==================================

    @FindBy(id = "first-name")
    private WebElement txtFirstName;

    @FindBy(id = "last-name")
    private WebElement txtLastName;

    @FindBy(id = "postal-code")
    private WebElement txtPostalCode;

    @FindBy(id = "continue")
    private WebElement btnContinue;

    @FindBy(id = "cancel")
    private WebElement btnCancel;

    // ==================================
    // Checkout Overview Locators
    // ==================================

    @FindBy(id = "finish")
    private WebElement btnFinish;

    @FindBy(className = "summary_info")
    private WebElement checkoutSummary;

    // ==================================
    // Checkout Complete Locators
    // ==================================

    @FindBy(className = "complete-header")
    private WebElement successMessage;

    @FindBy(className = "complete-text")
    private WebElement successDescription;

    // ==================================
    // Validation Message
    // ==================================

    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMessage;

    // ==================================
    // Enter Checkout Information
    // ==================================

    public void enterFirstName(String firstName) {

        wait.waitForElementVisible(txtFirstName);
        txtFirstName.clear();
        txtFirstName.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {

        wait.waitForElementVisible(txtLastName);
        txtLastName.clear();
        txtLastName.sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {

        wait.waitForElementVisible(txtPostalCode);
        txtPostalCode.clear();
        txtPostalCode.sendKeys(postalCode);
    }

    public void enterCheckoutDetails(String firstName,
                                     String lastName,
                                     String postalCode) {

        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    // ==================================
    // Button Actions
    // ==================================

    public void clickContinue() {

        wait.waitForElementClickable(btnContinue);
        btnContinue.click();
    }

    public void clickFinish() {

        wait.waitForElementClickable(btnFinish);
        btnFinish.click();
    }

    public void clickCancel() {

        wait.waitForElementClickable(btnCancel);
        btnCancel.click();
    }

    // ==================================
    // Validation Methods
    // ==================================

    public String getErrorMessage() {

        wait.waitForElementVisible(errorMessage);
        return errorMessage.getText();
    }

    public String getSuccessMessage() {

        wait.waitForElementVisible(successMessage);
        return successMessage.getText();
    }

    public String getSuccessDescription() {

        wait.waitForElementVisible(successDescription);
        return successDescription.getText();
    }

    public boolean isCheckoutSummaryDisplayed() {

        wait.waitForElementVisible(checkoutSummary);
        return checkoutSummary.isDisplayed();
    }

    public boolean isFinishButtonDisplayed() {

        wait.waitForElementVisible(btnFinish);
        return btnFinish.isDisplayed();
    }

    // ==================================
    // Utility Methods
    // ==================================

    public String getCurrentURL() {

        return driver.getCurrentUrl();
    }

    public String getPageTitle() {

        return driver.getTitle();
    }

}
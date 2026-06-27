package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtility;

public class LoginPage {

    WebDriver driver;
    WaitUtility wait;

    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;
        wait = new WaitUtility(driver);

        PageFactory.initElements(driver, this);
    }

    // ==========================
    // Locators
    // ==========================

    @FindBy(id = "user-name")
    private WebElement txtUsername;

    @FindBy(id = "password")
    private WebElement txtPassword;

    @FindBy(id = "login-button")
    private WebElement btnLogin;

    @FindBy(css = "h3[data-test='error']")
    private WebElement lblErrorMessage;

    @FindBy(className = "login_logo")
    private WebElement lblLoginLogo;

    // ==========================
    // Methods
    // ==========================

    // Enter Username
    public void enterUsername(String username) {

        wait.waitForElementVisible(txtUsername);
        txtUsername.clear();
        txtUsername.sendKeys(username);
    }

    // Enter Password
    public void enterPassword(String password) {

        wait.waitForElementVisible(txtPassword);
        txtPassword.clear();
        txtPassword.sendKeys(password);
    }

    // Click Login Button
    public void clickLogin() {

        wait.waitForElementClickable(btnLogin);
        btnLogin.click();
    }

    // Complete Login
    public void login(String username, String password) {

        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // Error Message
    public String getErrorMessage() {

        wait.waitForElementVisible(lblErrorMessage);
        return lblErrorMessage.getText();
    }

    // Login Button Visible
    public boolean isLoginButtonDisplayed() {

        wait.waitForElementVisible(btnLogin);
        return btnLogin.isDisplayed();
    }

    // Login Logo Visible
    public boolean isLoginLogoDisplayed() {

        wait.waitForElementVisible(lblLoginLogo);
        return lblLoginLogo.isDisplayed();
    }

    // Current URL
    public String getCurrentURL() {

        return driver.getCurrentUrl();
    }

    // Page Title
    public String getPageTitle() {

        return driver.getTitle();
    }

    // Verify Login Page
    public boolean isLoginPageDisplayed() {

        return txtUsername.isDisplayed()
                && txtPassword.isDisplayed()
                && btnLogin.isDisplayed();
    }

}
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtility;

public class MenuPage {

    WebDriver driver;
    WaitUtility wait;

    // Constructor
    public MenuPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WaitUtility(driver);

        PageFactory.initElements(driver, this);
    }

    // =====================================
    // Locators
    // =====================================

    // Menu Button
    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    // All Items
    @FindBy(id = "inventory_sidebar_link")
    private WebElement allItems;

    // About
    @FindBy(id = "about_sidebar_link")
    private WebElement about;

    // Logout
    @FindBy(id = "logout_sidebar_link")
    private WebElement logout;

    // Reset App State
    @FindBy(id = "reset_sidebar_link")
    private WebElement resetAppState;

    // Close Menu
    @FindBy(id = "react-burger-cross-btn")
    private WebElement closeMenu;

    // =====================================
    // Menu Actions
    // =====================================

    // Open Menu
    public void openMenu() {

        wait.waitForElementClickable(menuButton);
        menuButton.click();
    }

    // Close Menu
    public void closeMenu() {

        wait.waitForElementClickable(closeMenu);
        closeMenu.click();
    }

    // Click All Items
    public void clickAllItems() {

        openMenu();

        wait.waitForElementClickable(allItems);
        allItems.click();
    }

    // Click About
    public void clickAbout() {

        openMenu();

        wait.waitForElementClickable(about);
        about.click();
    }

    // Logout
    public void logout() {

        openMenu();

        wait.waitForElementClickable(logout);
        logout.click();
    }

    // Reset App State
    public void resetAppState() {

        openMenu();

        wait.waitForElementClickable(resetAppState);
        resetAppState.click();
    }

    // =====================================
    // Validation Methods
    // =====================================

    public boolean isMenuButtonDisplayed() {

        wait.waitForElementVisible(menuButton);

        return menuButton.isDisplayed();
    }

    public boolean isLogoutDisplayed() {

        openMenu();

        wait.waitForElementVisible(logout);

        return logout.isDisplayed();
    }

    public boolean isAboutDisplayed() {

        openMenu();

        wait.waitForElementVisible(about);

        return about.isDisplayed();
    }

    public boolean isResetAppStateDisplayed() {

        openMenu();

        wait.waitForElementVisible(resetAppState);

        return resetAppState.isDisplayed();
    }

    // =====================================
    // Utility Methods
    // =====================================

    public String getCurrentURL() {

        return driver.getCurrentUrl();
    }

    public String getPageTitle() {

        return driver.getTitle();
    }

}
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtility;

import java.util.List;

public class DashboardPage {

    WebDriver driver;
    WaitUtility wait;

    // Constructor
    public DashboardPage(WebDriver driver) {

        this.driver = driver;
        wait = new WaitUtility(driver);

        PageFactory.initElements(driver, this);
    }

    // ==========================
    // Locators
    // ==========================

    // Products Header
    @FindBy(className = "title")
    private WebElement lblProducts;

    // Menu Button
    @FindBy(id = "react-burger-menu-btn")
    private WebElement btnMenu;

    // Shopping Cart
    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCart;

    // Sort Dropdown
    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    // Product List
    @FindBy(className = "inventory_list")
    private WebElement productList;

    // All Product Cards
    @FindBy(className = "inventory_item")
    private List<WebElement> products;

    // Add To Cart Buttons
    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    private List<WebElement> addToCartButtons;

    // ==========================
    // Validation Methods
    // ==========================

    // Verify Page Title
    public String getPageTitle() {

        return driver.getTitle();
    }

    // Verify Current URL
    public String getCurrentURL() {

        return driver.getCurrentUrl();
    }

    // Verify Header
    public boolean isHeaderDisplayed() {

        wait.waitForElementVisible(lblProducts);

        return lblProducts.isDisplayed();
    }

    // Verify Menu
    public boolean isMenuDisplayed() {

        wait.waitForElementVisible(btnMenu);

        return btnMenu.isDisplayed();
    }

    // Verify Cart
    public boolean isCartDisplayed() {

        wait.waitForElementVisible(shoppingCart);

        return shoppingCart.isDisplayed();
    }

    // Verify Sort Dropdown
    public boolean isSortDropdownDisplayed() {

        wait.waitForElementVisible(sortDropdown);

        return sortDropdown.isDisplayed();
    }

    // Verify Product List
    public boolean isProductListDisplayed() {

        wait.waitForElementVisible(productList);

        return productList.isDisplayed();
    }

    // Verify Product Count
    public int getProductCount() {

        return products.size();
    }

    // Verify Add To Cart Buttons
    public boolean isAddToCartButtonDisplayed() {

        return addToCartButtons.size() > 0;
    }

    // Verify Dashboard Loaded
    public boolean isDashboardLoaded() {

        return isHeaderDisplayed()
                && isMenuDisplayed()
                && isCartDisplayed()
                && isSortDropdownDisplayed();
    }

}
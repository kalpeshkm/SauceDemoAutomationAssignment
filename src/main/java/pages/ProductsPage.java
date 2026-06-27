package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtility;

import java.util.List;

public class ProductsPage {

    WebDriver driver;
    WaitUtility wait;

    // Constructor
    public ProductsPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WaitUtility(driver);

        PageFactory.initElements(driver, this);
    }

    // ===========================
    // Locators
    // ===========================

    @FindBy(className = "inventory_list")
    private WebElement productList;

    @FindBy(className = "inventory_item")
    private List<WebElement> products;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement backpackBtn;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    private WebElement bikeLightBtn;

    @FindBy(id = "add-to-cart-sauce-labs-bolt-t-shirt")
    private WebElement tshirtBtn;

    @FindBy(id = "remove-sauce-labs-backpack")
    private WebElement removeBackpack;

    @FindBy(className = "shopping_cart_link")
    private WebElement cart;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "title")
    private WebElement header;

    // ===========================
    // Validation Methods
    // ===========================

    public boolean isProductsDisplayed() {

        wait.waitForElementVisible(productList);
        return productList.isDisplayed();
    }

    public int getProductCount() {

        return products.size();
    }

    public boolean isSortDropdownDisplayed() {

        wait.waitForElementVisible(sortDropdown);
        return sortDropdown.isDisplayed();
    }

    public boolean isHeaderDisplayed() {

        wait.waitForElementVisible(header);
        return header.isDisplayed();
    }

    public boolean isCartDisplayed() {

        wait.waitForElementVisible(cart);
        return cart.isDisplayed();
    }

    // ===========================
    // Add Product Methods
    // ===========================

    public void addFirstProduct() {

        wait.waitForElementClickable(backpackBtn);
        backpackBtn.click();
    }

    public void addSecondProduct() {

        wait.waitForElementClickable(bikeLightBtn);
        bikeLightBtn.click();
    }

    public void addThirdProduct() {

        wait.waitForElementClickable(tshirtBtn);
        tshirtBtn.click();
    }

    public void addMultipleProducts() {

        addFirstProduct();
        addSecondProduct();
        addThirdProduct();
    }

    // ===========================
    // Remove Product
    // ===========================

    public void removeFirstProduct() {

        wait.waitForElementClickable(removeBackpack);
        removeBackpack.click();
    }

    public boolean isRemoveButtonDisplayed() {

        return removeBackpack.isDisplayed();
    }

    // ===========================
    // Cart Methods
    // ===========================

    public void openCart() {

        wait.waitForElementClickable(cart);
        cart.click();
    }

    public String getCartBadgeCount() {

        wait.waitForElementVisible(cartBadge);
        return cartBadge.getText();
    }

    // ===========================
    // Sort Products
    // ===========================

    public void clickSortDropdown() {

        wait.waitForElementClickable(sortDropdown);
        sortDropdown.click();
    }

    // ===========================
    // Utility Methods
    // ===========================

    public String getCurrentURL() {

        return driver.getCurrentUrl();
    }

    public String getPageTitle() {

        return driver.getTitle();
    }

}
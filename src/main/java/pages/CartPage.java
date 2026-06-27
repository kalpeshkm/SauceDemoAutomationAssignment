package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtility;

import java.util.List;

public class CartPage {

    WebDriver driver;
    WaitUtility wait;

    // Constructor
    public CartPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WaitUtility(driver);

        PageFactory.initElements(driver, this);
    }

    // ===============================
    // Locators
    // ===============================

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> cartItems;

    @FindBy(className = "inventory_item_name")
    private WebElement firstProduct;

    @FindBy(className = "cart_quantity")
    private WebElement quantity;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(id = "remove-sauce-labs-backpack")
    private WebElement removeButton;

    @FindBy(className = "title")
    private WebElement cartTitle;

    // ===============================
    // Validation Methods
    // ===============================

    // Verify Cart Page
    public boolean isCartPageDisplayed() {

        wait.waitForElementVisible(cartTitle);
        return cartTitle.getText().equalsIgnoreCase("Your Cart");
    }

    // Verify Checkout Button
    public boolean isCheckoutButtonDisplayed() {

        wait.waitForElementVisible(checkoutButton);
        return checkoutButton.isDisplayed();
    }

    // Verify Product Available
    public boolean isProductDisplayed() {

        wait.waitForElementVisible(firstProduct);
        return firstProduct.isDisplayed();
    }

    // Cart Badge Count
    public String getBadgeCount() {

        wait.waitForElementVisible(cartBadge);
        return cartBadge.getText();
    }

    // Total Products in Cart
    public int getCartItemCount() {

        return cartItems.size();
    }

    // Product Name
    public String getProductName() {

        wait.waitForElementVisible(firstProduct);
        return firstProduct.getText();
    }

    // Product Quantity
    public String getProductQuantity() {

        wait.waitForElementVisible(quantity);
        return quantity.getText();
    }

    // ===============================
    // Button Actions
    // ===============================

    // Click Checkout
    public void clickCheckout() {

        wait.waitForElementClickable(checkoutButton);
        checkoutButton.click();
    }

    // Continue Shopping
    public void continueShopping() {

        wait.waitForElementClickable(continueShoppingButton);
        continueShoppingButton.click();
    }

    // Remove Product
    public void removeItem() {

        wait.waitForElementClickable(removeButton);
        removeButton.click();
    }

    // ===============================
    // Utility Methods
    // ===============================

    public String getCurrentURL() {

        return driver.getCurrentUrl();
    }

    public String getPageTitle() {

        return driver.getTitle();
    }

}
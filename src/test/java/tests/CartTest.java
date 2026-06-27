package tests;

import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;

    @BeforeMethod
    public void setupCart() {

        loginPage = new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));

        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
    }

    // TC_18 Add One Product
    @Test(priority = 18, description = "Verify user can add one product")
    public void addOneProduct() {

        productsPage.addFirstProduct();

        Assert.assertEquals(productsPage.getCartBadgeCount(), "1");
    }

    // TC_19 Add Multiple Products
    @Test(priority = 19, description = "Verify user can add multiple products")
    public void addMultipleProducts() {

        productsPage.addMultipleProducts();

        Assert.assertEquals(productsPage.getCartBadgeCount(), "3");
    }

    // TC_20 Remove Product
    @Test(priority = 20, description = "Verify user can remove product")
    public void removeProduct() {

        productsPage.addFirstProduct();

        Assert.assertTrue(productsPage.isRemoveButtonDisplayed());

        productsPage.removeFirstProduct();

        Assert.assertEquals(productsPage.getProductCount(), 6);
    }

    // TC_21 Verify Cart Badge Count
    @Test(priority = 21, description = "Verify cart badge count")
    public void verifyCartBadgeCount() {

        productsPage.addFirstProduct();

        Assert.assertEquals(productsPage.getCartBadgeCount(), "1");
    }

    // TC_22 Open Cart
    @Test(priority = 22, description = "Verify cart page opens successfully")
    public void openCart() {

        productsPage.addFirstProduct();

        productsPage.openCart();

        Assert.assertTrue(cartPage.isCartPageDisplayed());
    }

    // TC_23 Verify Product Details
    @Test(priority = 23, description = "Verify product details in cart")
    public void verifyProductDetails() {

        productsPage.addFirstProduct();

        productsPage.openCart();

        Assert.assertTrue(cartPage.isProductDisplayed());

        Assert.assertEquals(
                cartPage.getProductName(),
                "Sauce Labs Backpack");
    }

    // TC_24 Continue Shopping
    @Test(priority = 24, description = "Verify Continue Shopping button")
    public void continueShopping() {

        productsPage.addFirstProduct();

        productsPage.openCart();

        cartPage.continueShopping();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

}
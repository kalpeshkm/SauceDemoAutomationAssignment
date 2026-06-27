package tests;

import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;

    @BeforeMethod
    public void setupCheckout() {

        loginPage = new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));

        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);

        // Add Product
        productsPage.addFirstProduct();

        // Open Cart
        productsPage.openCart();

        // Click Checkout
        cartPage.clickCheckout();
    }

    // TC_25 Complete Checkout
    @Test(priority = 25)
    public void completeCheckout() {

        checkoutPage.enterCheckoutDetails(
                "Kalpesh",
                "Mali",
                "411001");

        checkoutPage.clickContinue();

        Assert.assertTrue(
                checkoutPage.isCheckoutSummaryDisplayed());

        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getSuccessMessage(),
                "Thank you for your order!");
    }

    // TC_26 Empty First Name
    @Test(priority = 26)
    public void emptyFirstName() {

        checkoutPage.enterCheckoutDetails(
                "",
                "Mali",
                "411001");

        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: First Name is required");
    }

    // TC_27 Empty Last Name
    @Test(priority = 27)
    public void emptyLastName() {

        checkoutPage.enterCheckoutDetails(
                "Kalpesh",
                "",
                "411001");

        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: Last Name is required");
    }

    // TC_28 Empty Postal Code
    @Test(priority = 28)
    public void emptyPostalCode() {

        checkoutPage.enterCheckoutDetails(
                "Kalpesh",
                "Mali",
                "");

        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: Postal Code is required");
    }

    // TC_29 Cancel Checkout
    @Test(priority = 29)
    public void cancelCheckout() {

        checkoutPage.clickCancel();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("cart"));
    }

    // TC_30 Verify Checkout Overview
    @Test(priority = 30)
    public void verifyCheckoutOverview() {

        checkoutPage.enterCheckoutDetails(
                "Kalpesh",
                "Mali",
                "411001");

        checkoutPage.clickContinue();

        Assert.assertTrue(
                checkoutPage.isCheckoutSummaryDisplayed());

        Assert.assertTrue(
                checkoutPage.isFinishButtonDisplayed());
    }

    // TC_31 Verify Success Message
    @Test(priority = 31)
    public void verifySuccessMessage() {

        checkoutPage.enterCheckoutDetails(
                "Kalpesh",
                "Mali",
                "411001");

        checkoutPage.clickContinue();

        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getSuccessMessage(),
                "Thank you for your order!");

        Assert.assertTrue(
                checkoutPage.getSuccessDescription().contains("Your order"));
    }

}
package tests;

import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class DashboardTest extends BaseTest {

    LoginPage loginPage;
    DashboardPage dashboardPage;

    @BeforeMethod
    public void loginApplication() {

        loginPage = new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));

        dashboardPage = new DashboardPage(driver);
    }

    // TC_10 Verify Page Title
    @Test(priority = 10, description = "Verify Dashboard Page Title")
    public void verifyPageTitle() {

        Assert.assertEquals(
                dashboardPage.getPageTitle(),
                "Swag Labs");
    }

    // TC_11 Verify Current URL
    @Test(priority = 11, description = "Verify Dashboard URL")
    public void verifyCurrentURL() {

        Assert.assertTrue(
                dashboardPage.getCurrentURL().contains("inventory"));
    }

    // TC_12 Verify Header
    @Test(priority = 12, description = "Verify Products Header")
    public void verifyHeader() {

        Assert.assertTrue(
                dashboardPage.isHeaderDisplayed());
    }

    // TC_13 Verify Menu Button
    @Test(priority = 13, description = "Verify Menu Button")
    public void verifyMenu() {

        Assert.assertTrue(
                dashboardPage.isMenuDisplayed());
    }

    // TC_14 Verify Shopping Cart
    @Test(priority = 14, description = "Verify Cart Icon")
    public void verifyCart() {

        Assert.assertTrue(
                dashboardPage.isCartDisplayed());
    }

    // TC_15 Verify Product List
    @Test(priority = 15, description = "Verify Product List")
    public void verifyProductList() {

        Assert.assertTrue(
                dashboardPage.isProductListDisplayed());

        Assert.assertTrue(
                dashboardPage.getProductCount() > 0);
    }

    // TC_16 Verify Sort Dropdown
    @Test(priority = 16, description = "Verify Sort Dropdown")
    public void verifySortDropdown() {

        Assert.assertTrue(
                dashboardPage.isSortDropdownDisplayed());
    }

    // TC_17 Verify Add To Cart Button
    @Test(priority = 17, description = "Verify Add To Cart Button")
    public void verifyAddToCartButton() {

        Assert.assertTrue(
                dashboardPage.isAddToCartButtonDisplayed());
    }

}
package tests;

import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MenuPage;

public class LogoutTest extends BaseTest {

    LoginPage loginPage;
    MenuPage menuPage;

    @BeforeMethod
    public void loginApplication() {

        loginPage = new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));

        menuPage = new MenuPage(driver);
    }

    // ===========================================
    // TC_32 Logout Successfully
    // ===========================================

    @Test(priority = 32, description = "Verify user can logout successfully")
    public void logoutSuccessfully() {

        menuPage.logout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo.com"));

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed());

    }

    // ===========================================
    // TC_33 Verify Login Page After Logout
    // ===========================================

    @Test(priority = 33, description = "Verify Login Page after Logout")
    public void verifyLoginPageAfterLogout() {

        menuPage.logout();

        Assert.assertEquals(
                loginPage.getPageTitle(),
                "Swag Labs");

        Assert.assertTrue(
                loginPage.isLoginButtonDisplayed());

    }

    // ===========================================
    // TC_34 Protected URL Validation
    // ===========================================

    @Test(priority = 34, description = "Verify Protected URL cannot be accessed after Logout")
    public void protectedURLValidation() {

        menuPage.logout();

        driver.navigate().back();

        String currentURL = driver.getCurrentUrl();

        Assert.assertFalse(
                currentURL.contains("inventory"));

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed());

    }

}
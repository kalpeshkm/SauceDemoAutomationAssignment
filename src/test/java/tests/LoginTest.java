package tests;

import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    LoginPage loginPage;

    @BeforeMethod
    public void pageSetup() {

        loginPage = new LoginPage(driver);
    }

    // 1. Valid Login
    @Test(priority = 1, description = "Verify user can login with valid credentials")
    public void validLogin() {

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }

    // 2. Invalid Login
    @Test(priority = 2, description = "Verify login with invalid username and password")
    public void invalidLogin() {

        loginPage.login("invalid_user", "invalid_password");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
    }

    // 3. Empty Username
    @Test(priority = 3, description = "Verify validation for empty username")
    public void emptyUsername() {

        loginPage.login("", "secret_sauce");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username is required");
    }

    // 4. Empty Password
    @Test(priority = 4, description = "Verify validation for empty password")
    public void emptyPassword() {

        loginPage.login("standard_user", "");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Password is required");
    }

    // 5. Empty Username and Password
    @Test(priority = 5, description = "Verify validation when both fields are empty")
    public void emptyUsernameAndPassword() {

        loginPage.login("", "");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username is required");
    }

    // 6. Locked User
    @Test(priority = 6, description = "Verify locked user cannot login")
    public void lockedUserLogin() {

        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

    // 7. Special Characters
    @Test(priority = 7, description = "Verify login using special characters")
    public void specialCharacterLogin() {

        loginPage.login("@#$%^&*", "!@#$%^");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
    }

    // 8. SQL Injection
    @Test(priority = 8, description = "Verify SQL Injection does not bypass login")
    public void sqlInjectionLogin() {

        loginPage.login("' OR '1'='1", "' OR '1'='1");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
    }

    // 9. Long Input
    @Test(priority = 9, description = "Verify login with very long username and password")
    public void longInputLogin() {

        String longText =
                "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";

        loginPage.login(longText, longText);

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
    }
}
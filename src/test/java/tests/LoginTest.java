package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage login = new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test
    public void invalidLoginTest() {

        LoginPage login = new LoginPage(driver);
        login.enterUsername("wrong_user");
        login.enterPassword("wrong_pass");
        login.clickLogin();

        Assert.assertTrue(login.getErrorMessage().contains("Username and password"));
    }

    @Test
    public void addToCartTest() {

        LoginPage login = new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        HomePage home = new HomePage(driver);
        home.addProductToCart();
        home.clickCart();

        Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
    }
}
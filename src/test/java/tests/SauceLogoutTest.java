package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SauceLoginPage;
import pages.SauceProductPage;

public class SauceLogoutTest extends BaseTest {

    @Test
    public void verifyLogout() {

        driver.get("https://www.saucedemo.com/");

        SauceLoginPage login = new SauceLoginPage(driver);

        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        SauceProductPage products = new SauceProductPage(driver);

        products.clickMenu();
        products.clickLogout();

        String currentUrl = driver.getCurrentUrl();

        System.out.println("After Logout URL: " + currentUrl);

        Assert.assertTrue(
            currentUrl.contains("saucedemo.com"),
            "Logout failed!"
        );

        Assert.assertTrue(
            driver.getPageSource().contains("Login"),
            "Login page did not appear!"
        );

        System.out.println("Logout successful!");
    }
}
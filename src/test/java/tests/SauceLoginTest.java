package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SauceLoginPage;

public class SauceLoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        driver.get("https://www.saucedemo.com/");

        SauceLoginPage login = new SauceLoginPage(driver);

        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(
            actualUrl.contains("inventory.html"),
            "Login failed!"
        );
    }
}
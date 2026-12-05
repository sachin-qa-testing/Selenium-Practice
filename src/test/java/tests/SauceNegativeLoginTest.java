package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SauceLoginPage;

public class SauceNegativeLoginTest extends BaseTest {

    @Test
    public void invalidLoginTest() {

        driver.get("https://www.saucedemo.com/");

        SauceLoginPage login = new SauceLoginPage(driver);

        login.enterUsername("standard_user");
        login.enterPassword("wrong_password");
        login.clickLogin();

        String errorMessage = login.getErrorMessage();

        System.out.println("Error Message: " + errorMessage);

        Assert.assertTrue(
            errorMessage.contains("Username and password do not match"),
            "Error message is incorrect!"
        );
    }
}
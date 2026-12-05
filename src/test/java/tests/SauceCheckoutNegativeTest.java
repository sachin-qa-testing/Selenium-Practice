package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SauceLoginPage;
import pages.SauceProductPage;
import pages.SauceCartPage;
import pages.SauceCheckoutPage;

public class SauceCheckoutNegativeTest extends BaseTest {

    @Test
    public void blankFirstNameTest() {

        driver.get("https://www.saucedemo.com/");

        // Login
        SauceLoginPage login = new SauceLoginPage(driver);

        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();
        System.out.println("After Login URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());

        // Add product to cart
        SauceProductPage products = new SauceProductPage(driver);

        products.addBackpackToCart();
        products.clickShoppingCart();

        // Open checkout
        SauceCartPage cart = new SauceCartPage(driver);
        cart.clickCheckout();
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Leave First Name blank
        SauceCheckoutPage checkout = new SauceCheckoutPage(driver);

        checkout.enterLastName("Pal");
        checkout.enterPostalCode("250001");
        checkout.clickContinue();

        // Verify error message
        String error = checkout.getErrorMessage();

        System.out.println("Checkout Error: " + error);

        Assert.assertTrue(
            error.contains("First Name is required"),
            "First Name validation is not working!"
        );
    }
}
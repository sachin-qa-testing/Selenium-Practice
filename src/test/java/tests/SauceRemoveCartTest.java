package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SauceLoginPage;
import pages.SauceProductPage;

public class SauceRemoveCartTest extends BaseTest {

    @Test
    public void verifyRemoveProductFromCart() {

        driver.get("https://www.saucedemo.com/");

        SauceLoginPage login = new SauceLoginPage(driver);

        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        SauceProductPage products = new SauceProductPage(driver);

        // Add product to cart
        products.addBackpackToCart();

        // Verify cart badge is displayed
        Assert.assertTrue(
            products.isCartBadgeDisplayed(),
            "Product was not added to cart!"
        );

        // Remove product from cart
        products.removeBackpackFromCart();

        // Verify cart badge is removed
        Assert.assertFalse(
            products.isCartBadgeDisplayed(),
            "Product was not removed from cart!"
        );

        System.out.println("Product removed successfully!");
    }
}
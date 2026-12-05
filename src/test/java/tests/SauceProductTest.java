package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SauceCartPage;
import pages.SauceCheckoutPage;
import pages.SauceLoginPage;
import pages.SauceProductPage;
import pages.SauceOverviewPage;



public class SauceProductTest extends BaseTest {

    @Test
    public void verifyProductCount() {

        driver.get("https://www.saucedemo.com/");

        SauceLoginPage login = new SauceLoginPage(driver);

        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        SauceProductPage products = new SauceProductPage(driver);

        int count = products.getProductCount();
        products.printProductNames();
        products.printProductPrices();
        String actualPrice = products.getFirstProductPrice();

        System.out.println("First Product Price: " + actualPrice);

        Assert.assertEquals(actualPrice, "$29.99",
        "First product price is incorrect!");
        products.addBackpackToCart();

        String cartCount = products.getCartBadgeCount();

        System.out.println("Cart Count: " + cartCount);

        Assert.assertEquals(cartCount, "1",
        "Product was not added to cart!");
        products.clickShoppingCart();

        SauceCartPage cart = new SauceCartPage(driver);

        String productName = cart.getCartProductName();
 
        System.out.println("Cart Product: " + productName);

        Assert.assertEquals(productName, "Sauce Labs Backpack",
        "Incorrect product in cart!");
        cart.clickCheckout();

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(
        currentUrl.contains("checkout-step-one.html"),
        "Checkout page did not open!"
);
        
        SauceCheckoutPage checkout = new SauceCheckoutPage(driver);

         checkout.enterFirstName("Sachin");
         checkout.enterLastName("Pal");
         checkout.enterPostalCode("250001");

        checkout.clickContinue();
        String overviewUrl = driver.getCurrentUrl();

        System.out.println("Overview URL: " + overviewUrl);

        Assert.assertTrue(
        overviewUrl.contains("checkout-step-two.html"),
         "Checkout overview page did not open!"
);
        SauceOverviewPage overview = new SauceOverviewPage(driver);

       overview.clickFinish();

       String message = overview.getConfirmationMessage();

       System.out.println("Order Confirmation: " + message);

        Assert.assertEquals(
        message,
      "Thank you for your order!",
       "Order was not placed successfully!"
);

        System.out.println("Total Products: " + count);

        Assert.assertEquals(count, 6, "Product count is incorrect!");
    }
}
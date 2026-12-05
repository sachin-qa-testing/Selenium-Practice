package tests;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SauceLoginPage;
import pages.SauceProductPage;

public class SauceSortingTest extends BaseTest {

    @Test
    public void verifyPriceLowToHigh() {

        driver.get("https://www.saucedemo.com/");

        SauceLoginPage login = new SauceLoginPage(driver);

        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();
        System.out.println("URL: " + driver.getCurrentUrl());

        SauceProductPage products = new SauceProductPage(driver);

        products.sortPriceLowToHigh();

        List<Double> prices = products.getProductPrices();

        System.out.println("Sorted Prices: " + prices);

        for (int i = 0; i < prices.size() - 1; i++) {

            Assert.assertTrue(
                prices.get(i) <= prices.get(i + 1),
                "Products are not sorted correctly!"
            );
        }
    }
}
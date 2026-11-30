package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import org.testng.Assert;
public class GoogleTest extends BaseTest {

    @Test
    public void openGoogle() {
        String actualTitle = driver.getTitle();

        System.out.println("Page Title: " + actualTitle);

        Assert.assertTrue(actualTitle.contains("Google"));
        System.out.println("Google Website Opened");

    }
}
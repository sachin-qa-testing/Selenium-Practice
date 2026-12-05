
package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import org.testng.Assert;


public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void loginTest() {
    driver.get("https://the-internet.herokuapp.com/login");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("tomsmith");

        loginPage.enterPassword("SuperSecretPassword!");

        loginPage.clickLogin();
        System.out.println("Current URL: " + driver.getCurrentUrl());

        String message = loginPage.getSuccessMessage();
        System.out.println("Website Message: " + message);

        Assert.assertTrue(message.contains("You logged into a secure area!"));

        System.out.println("Login Test Passed");
    }
    @Test(priority = 2)
      public void invalidLoginTest() {
    driver.get("https://the-internet.herokuapp.com/login");
    LoginPage loginPage = new LoginPage(driver);

    loginPage.enterUsername("tomsmith");

    loginPage.enterPassword("WrongPassword123");

    loginPage.clickLogin();

    String message = loginPage.getSuccessMessage();

    System.out.println("Website Message: " + message);

    Assert.assertTrue(message.contains("Your password is invalid!"));
   // Assert.fail("Testing Screenshot");

    System.out.println("Negative Login Test Passed");
}
    @Test(priority = 3)
     public void logoutTest() {
    driver.get("https://the-internet.herokuapp.com/login");
    LoginPage loginPage = new LoginPage(driver);

    
    loginPage.enterUsername("tomsmith");
    loginPage.enterPassword("SuperSecretPassword!");
    loginPage.clickLogin();

    // Step 2: Logout
    loginPage.clickLogout();

    // Step 3: Verify login page
    String currentUrl = driver.getCurrentUrl();

    System.out.println("Current URL: " + currentUrl);

    Assert.assertTrue(currentUrl.contains("/login"));

    System.out.println("Logout Test Passed");
}
}

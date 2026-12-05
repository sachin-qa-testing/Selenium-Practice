package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SauceCartPage {

    WebDriver driver;

    By cartProductName = By.className("inventory_item_name");
    By checkoutButton = By.id("checkout");
    public SauceCartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getCartProductName() {
        return driver.findElement(cartProductName).getText();
    }
  public void clickCheckout() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(
        ExpectedConditions.elementToBeClickable(checkoutButton)
    ).click();
}
}
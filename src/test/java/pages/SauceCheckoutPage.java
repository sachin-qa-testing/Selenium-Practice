package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class SauceCheckoutPage {

    WebDriver driver;

    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");
    By continueButton = By.id("continue");

    public SauceCheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterFirstName(String first) {
        driver.findElement(firstName).sendKeys(first);
    }

    public void enterLastName(String last) {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(
        ExpectedConditions.visibilityOfElementLocated(lastName)
    ).sendKeys(last);
}
    public void enterPostalCode(String postal) {
        driver.findElement(postalCode).sendKeys(postal);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }
    public String getErrorMessage() {
    return driver.findElement(
        By.cssSelector("[data-test='error']")
    ).getText();
}
}
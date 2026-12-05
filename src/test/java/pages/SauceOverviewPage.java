package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceOverviewPage {

    WebDriver driver;

    By finishButton = By.id("finish");
    By confirmationMessage = By.className("complete-header");

    public SauceOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }
}
package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SauceProductPage {

    WebDriver driver;

    By productNames = By.className("inventory_item_name");
    By productPrices = By.className("inventory_item_price");
    By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");
    By shoppingCart = By.className("shopping_cart_link");
    By sortDropdown = By.className("product_sort_container");
    By menuButton = By.id("react-burger-menu-btn");
    By logoutButton = By.id("logout_sidebar_link");

    public SauceProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getProductCount() {
        return driver.findElements(productNames).size();
    }
    public void printProductNames() {

    List<WebElement> products =
        driver.findElements(productNames);

    for (WebElement product : products) {
        System.out.println(product.getText());
    }

     } 
     public void printProductPrices() {

    List<WebElement> prices =
        driver.findElements(productPrices);

    for (WebElement price : prices) {
        System.out.println(price.getText());
    }
}
public String getFirstProductPrice() {

    return driver.findElements(productPrices)
                 .get(0)
                 .getText();
}
public void addBackpackToCart() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(
        ExpectedConditions.elementToBeClickable(addToCartButton)
    ).click();

    wait.until(
        ExpectedConditions.visibilityOfElementLocated(cartBadge)
    );
}
 public void removeBackpackFromCart() {
    driver.findElement(
        By.id("remove-sauce-labs-backpack")
    ).click();
}
public boolean isCartBadgeDisplayed() {
    return driver.findElements(cartBadge).size() > 0;
}

public String getCartBadgeCount() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    return wait.until(
        ExpectedConditions.visibilityOfElementLocated(cartBadge)
    ).getText();
}
public void clickShoppingCart() {
    driver.findElement(shoppingCart).click();
}
public void sortPriceLowToHigh() {
    Select sort = new Select(driver.findElement(sortDropdown));
    sort.selectByValue("lohi");
}
public List<Double> getProductPrices() {

    List<WebElement> prices = driver.findElements(productPrices);

    List<Double> priceList = new ArrayList<>();

    for (WebElement price : prices) {
        String value = price.getText().replace("$", "");
        priceList.add(Double.parseDouble(value));
    }

    return priceList;
}
     public void clickMenu() {
     driver.findElement(menuButton).click();
}

    public void clickLogout() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(
        ExpectedConditions.elementToBeClickable(logoutButton)
    ).click();
}
}
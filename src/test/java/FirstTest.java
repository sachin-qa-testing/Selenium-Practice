import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        System.out.println("Browser Launched");
    }

    @Test
    public void loginTest() {
        driver.get("https://the-internet.herokuapp.com/");
        System.out.println("Page Title: " + driver.getTitle());
    }

    @Test
    public void searchTest() {
        driver.get("https://www.google.com/");
        System.out.println("Page Title: " + driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
        System.out.println("Browser Closed");
    }
}
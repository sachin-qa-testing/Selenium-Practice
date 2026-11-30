import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement button = driver.findElement(By.xpath("//button[text()='Copy Text']"));
        //[text()='Copy Text'] = jiska visible text Copy Text h

        Actions actions = new Actions(driver);

        actions.doubleClick(button).perform();

    }
}
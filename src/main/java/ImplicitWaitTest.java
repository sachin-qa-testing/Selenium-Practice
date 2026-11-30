import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class ImplicitWaitTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

        WebElement start = driver.findElement(By.cssSelector("#start button"));

        start.click();

        WebElement result = driver.findElement(By.cssSelector("#finish h4"));

        System.out.println("Result: " + result.getText());

        // driver.quit();
    }
}
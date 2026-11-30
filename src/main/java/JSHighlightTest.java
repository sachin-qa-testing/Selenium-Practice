import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

public class JSHighlightTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/login");

        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
    "arguments[0].style.border='5px solid blue';" +
    "arguments[1].style.border='5px solid red';",
    username, password
);
    }
}
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

public class JSScrollElementTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/");

        WebElement link = driver.findElement(By.linkText("WYSIWYG Editor"));
        //By.linkText() → kisi link ko uske visible text se find karta hai.
        //WYSIWYG Editor" → webpage par link ka exact text hai.
        //scrollIntoView() sirf element tak scroll karta hai, click nahi karta.

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView();", link);

    }
}
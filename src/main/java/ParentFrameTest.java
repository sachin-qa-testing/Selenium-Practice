import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ParentFrameTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/nested_frames");

        // Main page se top frame mein jana
        driver.switchTo().frame("frame-top");

        // Top frame se left frame mein jana
        driver.switchTo().frame("frame-left");

        System.out.println("Inside: " +
            driver.findElement(By.tagName("body")).getText());

        // Ek level peeche jana
       driver.switchTo().parentFrame();

       driver.switchTo().frame("frame-right");

        System.out.println("Right Frame: " +
        driver.findElement(By.tagName("body")).getText());

        driver.switchTo().defaultContent();

        System.out.println("Back to Main Page: " + driver.getTitle());

        // Direct main page par wapas jana
        driver.switchTo().defaultContent();

        System.out.println("Back to Main Page: " +
            driver.getTitle());
    }
}
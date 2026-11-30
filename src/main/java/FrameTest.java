
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FrameTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/iframe");

        driver.switchTo().frame("mce_0_ifr");

        WebElement text = driver.findElement(By.id("tinymce"));
        text.click();
        text.clear();
        text.sendKeys("I am learning Selenium Frames.");

        System.out.println("Text: " + text.getText());

        driver.switchTo().defaultContent();
    }
}
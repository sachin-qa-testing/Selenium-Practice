import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Alert;

public class PromptAlertTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        Alert alert = driver.switchTo().alert();

        System.out.println("Alert Text: " + alert.getText());

        alert.sendKeys("Sachin");

        alert.accept();

        System.out.println("Result: " +
            driver.findElement(By.id("result")).getText());
    }
}
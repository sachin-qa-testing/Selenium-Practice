import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Point;
import org.openqa.selenium.Dimension;


public class GetLocationSizeTest {
    public static void main(String[]args){
        WebDriver driver = new ChromeDriver();

driver.get("https://the-internet.herokuapp.com/login");

WebElement username = driver.findElement(By.id("username"));

Point location = username.getLocation();

Dimension size = username.getSize();

System.out.println("Location: " + location);

System.out.println("Size: " + size);

// driver.quit();


    }
    
}

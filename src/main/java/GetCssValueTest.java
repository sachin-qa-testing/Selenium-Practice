import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


 public class GetCssValueTest {
    public static void main(String[]args){
        WebDriver driver = new ChromeDriver();
        driver.get("http:/the-internet.herokuapp.com/login");
        WebElement username = driver.findElement(By.id("username"));
        String color = username.getCssValue("color");
        System.out.println("text color:" +color);
    }
    
    
}

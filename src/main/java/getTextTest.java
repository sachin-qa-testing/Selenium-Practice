import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement; 
public class getTextTest{
public static void main(String[]args){
    WebDriver driver = new ChromeDriver();
    driver.get("https://the-internet.herokuapp.com/");
    WebElement heading = driver.findElement(By.tagName("h1"));
    String text = heading.getText();
    System.out.println("heading text: +text");  
}
}



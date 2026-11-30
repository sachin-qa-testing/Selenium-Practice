import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;//Ye Selenium ki interactions package ke andar available Actions class ko import karta hai.

public class MouseHoverTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/hovers");

        WebElement image = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));

        Actions actions = new Actions(driver);//iske through hum mouse ya keyboard ka action perform kr skte h 

        actions.moveToElement(image).perform();//mouse ko image ke upr le jta h

        System.out.println("Mouse hover performed!");

        //driver.quit();
    }
}
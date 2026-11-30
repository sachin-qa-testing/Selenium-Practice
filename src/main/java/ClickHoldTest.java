import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ClickHoldTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://jqueryui.com/draggable/");

        driver.switchTo().frame(0);

        WebElement box = driver.findElement(By.id("draggable"));

        Actions actions = new Actions(driver);

        actions.clickAndHold(box)//box ko mouse se pkdna
               .moveByOffset(100, 50)//mouse ko starting position se 100 px right or 50px down le jaana
               .release()//mouse chod dena 
               .perform();//poora action perform krna
                System.out.println("box moved !");
                

    }
}
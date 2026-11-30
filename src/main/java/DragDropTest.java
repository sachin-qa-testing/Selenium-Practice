import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DragDropTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://jqueryui.com/droppable/");

        driver.switchTo().frame(0);// 0 means frame ke pehle iframe me jaana 

        WebElement source = driver.findElement(By.id("draggable"));//jisko drag krna h

        WebElement target = driver.findElement(By.id("droppable"));//jsko drop krna h 

        Actions actions = new Actions(driver);

        actions.dragAndDrop(source, target).perform();

        System.out.println("Drag and Drop Completed!");


    }
}
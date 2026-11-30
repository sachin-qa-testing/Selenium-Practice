import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
public class CheckboxTest {
    public static void main(String[]args){

System.out.println("TEST RUNNING");

WebDriver driver = new ChromeDriver();

driver.get("https://the-internet.herokuapp.com/checkboxes");

WebElement checkbox1 = driver.findElement(
    By.xpath("//form[@id='checkboxes']/input[1]")
);

WebElement checkbox2 = driver.findElement(
    By.xpath("//form[@id='checkboxes']/input[2]")
);

System.out.println("Checkbox 1 selected: " + checkbox1.isSelected());

System.out.println("Checkbox 2 selected: " + checkbox2.isSelected());

checkbox1.click();

checkbox2.click();

System.out.println("After clicking:");

System.out.println("Checkbox 1 selected: " + checkbox1.isSelected());

System.out.println("Checkbox 2 selected: " + checkbox2.isSelected());

// driver.quit();


    }
}



    
 

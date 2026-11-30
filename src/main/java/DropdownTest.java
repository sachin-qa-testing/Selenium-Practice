import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropdownTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdown = driver.findElement(By.id("dropdown"));

        Select select = new Select(dropdown);

           select.selectByIndex(2);

        WebElement selectedOption = select.getFirstSelectedOption();

        System.out.println("Selected Option: " + selectedOption.getText());
        System.out.println("Multiple: " + select.isMultiple());
    }
}
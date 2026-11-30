
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class MultiDropdownTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.selenium.dev/selenium/web/formPage.html");

        WebElement dropdown = driver.findElement(By.name("multi"));

        Select select = new Select(dropdown);

        System.out.println("Multiple: " + select.isMultiple());

        select.selectByIndex(0);

        select.selectByIndex(1);
select.deselectByIndex(0);

System.out.println("Remaining selected options:");

for (WebElement option : select.getAllSelectedOptions()) {
    System.out.println(option.getText());
}
        }
    }

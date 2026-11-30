import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

public class WindowTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/windows");

        String parentWindow = driver.getWindowHandle();

        driver.findElement(By.linkText("Click Here")).click();

        for (String window : driver.getWindowHandles()) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);

                System.out.println("Child Title: " + driver.getTitle());

                driver.close();
            }
        }

        driver.switchTo().window(parentWindow);

        System.out.println("Parent Title: " + driver.getTitle());

        driver.quit();
    }
}
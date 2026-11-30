import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class JavaScriptExecutorTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/");

        JavascriptExecutor js = (JavascriptExecutor) driver;//driver ko javascriptexecutor ke roop me use krr rhe h

        js.executeScript("window.scrollBy(0, 500)");  

        System.out.println("Page Scrolled!");

    }
}
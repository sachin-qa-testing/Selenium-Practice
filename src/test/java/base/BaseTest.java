
package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;

public class BaseTest {

    public WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/login");
        //showDateTime();
    }

   @AfterMethod
   public void tearDown() {

        if (driver != null) {
        driver.quit();
    }
}
public void takeScreenshot(String testName) throws IOException {

    TakesScreenshot screenshot = (TakesScreenshot) driver;

    File source = screenshot.getScreenshotAs(OutputType.FILE);

    String dateTime = LocalDateTime.now().toString().replace(":", "-");

    File destination = new File("screenshots/" + testName + "_" + dateTime + ".png");
    Files.copy(source.toPath(), destination.toPath());
}
/*public void showDateTime() {

    LocalDateTime now = LocalDateTime.now();

    System.out.println("Current Date Time: " + now);
}*/
    }


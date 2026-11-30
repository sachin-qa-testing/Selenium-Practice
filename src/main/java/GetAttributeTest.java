
    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.chrome.ChromeDriver;
    import org.openqa.selenium.By;
    import org.openqa.selenium.WebElement;

     public class GetAttributeTest{
         
        public static void main(String[]args ){
            WebDriver driver = new ChromeDriver();
            driver.get("https://the-internet.herokuapp.com/login");
            WebElement username = driver.findElement(By.id("username"));
            String value = username.getAttribute("placeholder");
            System.out.println("placeholder:" +value);
            WebElement password = driver.findElement(By.id("password"));
            System.out.println("password type:" +password.getAttribute("type"));
            System.out.println("Username type:" +username.getAttribute("type"));                                                 
        } 
     }    


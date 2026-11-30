import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class DataProviderTest {

    @DataProvider(name = "loginData")
    public Object[][] getData() {

        return new Object[][] {
            {"sachin", "12345"},
            {"testuser", "abc123"},
            {"admin", "admin123"}
        };
    }

   @Test(dataProvider = "loginData", groups = {"smoke"})
    public void loginTest(String username, String password) {

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }
}